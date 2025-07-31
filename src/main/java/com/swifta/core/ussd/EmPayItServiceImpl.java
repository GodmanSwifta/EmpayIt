package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.enums.EventType;
import com.swifta.core.enums.TicketStatus;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import com.swifta.core.models.Ticket;
import com.swifta.core.repository.AgentRepository;
import com.swifta.core.repository.CustomerRepository;
import com.swifta.core.repository.TicketRepository;
import com.swifta.core.responses.*;
import com.swifta.core.service.EventService;
import com.swifta.core.service.TicketBouquetService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmPayItServiceImpl implements EmPayItService {

    private final EventService eventService;
    private final CustomerRepository customerRepository;
    private final TicketBouquetService ticketBouquetService;
    private final AgentRepository agentRepository;
    private final TicketRepository ticketRepository;

    public EmPayItServiceImpl(EventService eventService,
                              CustomerRepository customerRepository,
                              TicketBouquetService ticketBouquetService,
                              ModelMapper modelMapper, AgentRepository agentRepository, TicketRepository ticketRepository) {
        this.eventService = eventService;
        this.customerRepository = customerRepository;
        this.ticketBouquetService = ticketBouquetService;
        this.agentRepository = agentRepository;
        this.ticketRepository = ticketRepository;
    }


    @Override
    public CustomerResponse validateCustomer(String phone) {
        Customer customer = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "phone", phone));

        return new CustomerResponse(customer);
    }

    @Override
    public AgentResponse validateAgent(String phone) {
        Agent agent = agentRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Agent", "phone", phone));

        return new AgentResponse(agent);
    }

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest createCustomer) {
        Customer customer = customerRepository.findByPhone(createCustomer.getPhone())
                .orElseGet(() -> customerRepository.save(Customer.builder()
                        .phone(createCustomer.getPhone())
                        .firstName(createCustomer.getFirstName())
                        .lastName(createCustomer.getLastName())
                        .userId(IdConfig.generateCustomerId())
                        .active(true)
                        .build()));
        return new CustomerResponse(customer);
    }

    @Override
    public List<ResendTicketResponse> confirmResend(String phone) {
        List<Ticket> tickets = ticketRepository.findByCustomer_PhoneAndStatus(phone, TicketStatus.RESERVED);

        if( tickets == null || tickets.isEmpty()){
            throw new ResourceNotFoundException("Ticket", "customerPhone",phone);
        }


        return tickets.stream()
                .map(ticket-> ResendTicketResponse.builder()
                .ticketId(ticket.getTicketId())
                .eventName(ticket.getEvent().getName())
                .name(ticket.getCustomer().getFullName())
                .build())
                .collect(Collectors.toList());
    }

    @Override
    public boolean validateTicket(String phoneNumber, String numberOfTicket) {
        return false;
    }

    @Override
    public void processRefund(String phoneNumber, String numberOfTicket) {
    }

    @Override
    public List<EventTypeResponse> getAllEventTypes() {
        return Arrays.stream(EventType.values()).map(EventTypeResponse::new).collect(Collectors.toList());
    }

    @Override
    public List<EventResponse> getEventsByType(String eventType) {
        //TODO: DISCUSS LIMITING OF RESULTS TO MAX NUMBER
        return eventService.findByType(eventType, PageRequest.ofSize(20))
                .map(eventDto -> EventResponse.builder()
                        .eventId(eventDto.getEventId())
                        .eventName(eventDto.getName())
                        .merchantId(eventDto.getMerchantId())
                        .merchantName(eventDto.getMerchantName())
                        .eventDate(eventDto.getDateTime())
                        .build()).getContent();
    }

    @Override
    public List<TicketBouquetResponse> getTicketBouquetsByEventId(String eventId) {
        return ticketBouquetService.findByEventId(eventId).stream()
                .map(TicketBouquetResponse::new)
                .collect(Collectors.toList());
    }

}
