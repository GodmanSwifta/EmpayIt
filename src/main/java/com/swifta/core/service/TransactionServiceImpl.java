package com.swifta.core.service;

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
import com.swifta.core.service.payment.PaymentServiceProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.thymeleaf.util.StringUtils;

import java.util.Optional;

import static com.swifta.core.helper.IdConfig.generateTransactionId;
import static java.util.Objects.isNull;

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

    public static final String PAYMENT_PROVIDER = "momo";//TODO: MAKE DYNAMIC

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
    public void initiatePayment(InitiatePaymentRequest request) {
        var transaction = transactionRepository.findByTransactionId(request.getTransactionId())
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "transactionId", request.getTransactionId()));

        var customer = transaction.getCustomer();
        var msisdn = customer.getPhone();
        var result = paymentProcessor.makePayment(PaymentIntegrationDto.<PaymentRequestDto>builder()
                .provider(PAYMENT_PROVIDER)
                .content(PaymentRequestDto.builder()
                        .pin(request.getPaymentPin())
                        .amount(transaction.getAmount())
                        .reference(transaction.getReference())
                        .msisdn(msisdn)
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
        var bouquet = bouquetService.getTicketConfig(request.getBouquetId());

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
