package com.swifta.core.service;

import com.swifta.core.dto.filters.TransactionFilter;
import com.swifta.core.dto.payment.PaymentIntegrationDto;
import com.swifta.core.dto.payment.PaymentRequestDto;
import com.swifta.core.dto.request.CreateTransactionRequest;
import com.swifta.core.dto.request.InitiatePaymentRequest;
import com.swifta.core.enums.BuyerType;
import com.swifta.core.enums.PaymentStatus;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.event.PaymentEvent;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.*;
import com.swifta.core.repository.TransactionRepository;
import com.swifta.core.responses.CreateTransactionResponse;
import com.swifta.core.responses.InitiatePaymentResponse;
import com.swifta.core.service.payment.PaymentServiceProcessor;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.swifta.core.helper.IdConfig.generateTransactionId;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final EventService eventService;
    private final AgentService agentService;
    private final CustomerService customerService;
    private final TicketBouquetService bouquetService;
    private final PaymentServiceProcessor paymentProcessor;
    private final TransactionRepository transactionRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Value("${app.payment.provider}")
    public String PAYMENT_PROVIDER;

    @Override
    public CreateTransactionResponse createTransaction(CreateTransactionRequest request) {

        var validationResult = validateRequest(request);

        var agent = validationResult.agent;
        var customer = validationResult.customer;
        var event = validationResult.event;
        var bouquet = validationResult.bouquet;

        var transaction = transactionRepository.save(Transaction.builder()
                .transactionId(generateTransactionId())
                .amount(bouquet.getAmount())
                .ticketCount(request.getTicketCount())
                .description(generateDescription(bouquet, request.getTicketCount(), event.getName()))
                .reference(generateTransactionReference())
                .bulkBuy(validationResult.bulkBuy)
                .customer(customer)
                .agent(agent)
                .event(event)
                .merchant(event.getMerchant())
                .bouquet(bouquet)
                .customerName(Optional.ofNullable(customer.getFirstName()).orElse(""))
                .paymentStatus(PaymentStatus.PENDING)
                .buyerType(request.getType())
                .build());

        return CreateTransactionResponse.builder()
                .transactionId(transaction.getTransactionId())
                .amount(transaction.getAmount())
                .reference(transaction.getReference())
                .build();
    }

    //TODO: POSSIBLE RETURN TYPE DEPENDENT ON PAYMENT PROVIDER
    @Override
    public InitiatePaymentResponse initiatePayment(InitiatePaymentRequest request) {
        var transaction = transactionRepository.findByTransactionId(request.getTransactionId())
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "transactionId", request.getTransactionId()));

        var customer = transaction.getCustomer();
        var msisdn = customer.getPhone();
        var result = paymentProcessor.makePayment(PaymentIntegrationDto.<PaymentRequestDto>builder()
                .provider(PAYMENT_PROVIDER)
                .content(PaymentRequestDto.builder()
                        .msisdn(msisdn)
                        .pin(request.getPaymentPin())
                        .amount(transaction.getAmount())
                        .reference(transaction.getReference())
                        .narration(transaction.getDescription())
                        .build())
                .build());

        transaction.setFee(result.getFee());
        transaction.setMetadata(result.getMetadata());
        transaction.setGatewayMessage(result.getMessage());
        transaction.setPaymentStatus(result.getPaymentStatus());
        transaction.setPaymentReference(result.getPaymentRef());
        transaction.setPaymentMethod(result.getPaymentMethod());
        transaction = transactionRepository.save(transaction);

        applicationEventPublisher.publishEvent(PaymentEvent.builder()
                .msisdn(msisdn)
                .amount(transaction.getAmount())
                .bouquet(transaction.getBouquet())
                .ticketCount(transaction.getTicketCount())
                .customerName(transaction.getCustomerName())
                .paymentStatus(transaction.getPaymentStatus())
                .transactionReference(transaction.getReference())
                .build());

        return InitiatePaymentResponse.builder()
                .transactionId(transaction.getTransactionId())
                .paymentStatus(transaction.getPaymentStatus())
                .build();
    }

    @Override
    public Page<Transaction> listTransactions(String merchantId, TransactionFilter filter, int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Specification<Transaction> spec = ((root, query, criteriaBuilder) -> {
            List<Predicate> predicateList = new ArrayList<>();

            if (!StringUtils.isEmpty(filter.getMerchantId())) {
                predicateList.add(criteriaBuilder.equal(root.get("merchant").get("merchantId"), filter.getMerchantId()));
            }

            if (!StringUtils.isEmpty(filter.getCustomerName())) {
                predicateList.add(criteriaBuilder.equal(root.get("customerName"), filter.getCustomerName()));
            }

            if (nonNull(filter.getTransactionIds()) && !filter.getTransactionIds().isEmpty()) {
                predicateList.add(root.get("transactionId").in(filter.getTransactionIds()));
            }

            if (nonNull(filter.getBulkBuy())) {
                predicateList.add(criteriaBuilder.equal(root.get("bulkBuy"), filter.getBulkBuy()));
            }

            if (nonNull(filter.getPaymentStatus())) {
                predicateList.add(criteriaBuilder.equal(root.get("paymentStatus"), filter.getPaymentStatus()));
            }


            if (filter.getFrom() != null) {
                predicateList.add(criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"),
                        LocalDateTime.of(filter.getFrom(),
                                LocalTime.MIN)));
            }
            if (filter.getTo() != null) {
                predicateList.add(criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), LocalDateTime.of(filter.getTo(),
                        LocalTime.MAX)));
            }

            return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
        });
        return transactionRepository.findAll(spec, pageable);
    }

    @Override
    public Transaction getTransaction(String merchantId, String transactionId) {
        if (StringUtils.isEmpty(merchantId)) {
            //TODO: VALIDATE ONLY ADMIN CAN DO THIS
            return transactionRepository.findByTransactionId(transactionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Transaction", "transactionId", transactionId));
        }
        return transactionRepository.findByMerchant_MerchantIdAndTransactionId(merchantId, transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "transactionId", transactionId));
    }

    @Override
    public Transaction getTransactionByReference(String reference) {
        return transactionRepository.findByReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "reference", reference));
    }

    private TransactionValidationResult validateRequest(CreateTransactionRequest request) {
        Agent agent = null;
        Customer customer = null;

        var event = eventService.getEvent(request.getEventId());

        if (BuyerType.CUSTOMER.equals(request.getType())) {
            customer = customerService.getByUserId(request.getBuyerId());
        }

        if (BuyerType.AGENT.equals(request.getType())) {
            if (StringUtils.isEmpty(request.getAgentCustomerMsisdn())) {
                throw new BadRequestException("Customer msisdn is required");
            }
            agent = agentService.getByUserId(request.getBuyerId());
            customer = customerService.saveDummyCustomer(request.getAgentCustomerMsisdn(), event.getMerchant().getMerchantId());
        }

        if (isNull(agent) && isNull(customer)) {
            throw new BadRequestException("Buyer must be a Customer or Agent");
        }

        if (request.getTicketCount() < 1) {
            throw new BadRequestException("Ticket Count must be greater than or equal to one");
        }
        var bouquet = bouquetService.getTicketBouquet(request.getBouquetId());

        reserveTicketsForPurchase(request.getTicketCount(), bouquet);

        return new TransactionValidationResult(agent, customer, event, bouquet, request.getTicketCount() > 1);
    }

    private void reserveTicketsForPurchase(int ticketCount, TicketBouquet bouquet) {
        bouquetService.reserveTickets(ticketCount, bouquet);
    }

    private record TransactionValidationResult(
            Agent agent,
            Customer customer,
            Event event,
            TicketBouquet bouquet,
            boolean bulkBuy
    ) {
    }

    private String generateTransactionReference() {
        String reference = IdConfig.generateTransactionReference();
        Optional<Transaction> transaction = transactionRepository.findByReference(reference);
        if (transaction.isPresent()) {
            return generateTransactionReference();
        }
        return reference;
    }

    private String generateDescription(TicketBouquet bouquet, int ticketCount, String eventName) {
        return String.format("Purchase of %s %s tickets for %s", ticketCount, bouquet.getName(), eventName);
    }
}
