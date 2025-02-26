package com.swifta.core.dto;

import com.swifta.core.models.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketDto {

    private long id;

    private String ticketId;

    private String name;

    private CustomerDto customer;

    private MerchantDto merchant;

    private EventDto event;

    private CustomerMerchantDto customerMerchant;

    private String createdBy;

    private int status;
    private double amount;

    private int transaction;

    private TicketConfigDto config;


    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public TicketDto(Ticket ticket) {
        this.id = ticket.getId();
        this.ticketId = ticket.getTicketId();
        this.status = ticket.getStatus();
        this.name = ticket.getName();
        this.amount = ticket.getAmount();

        this.createdBy = ticket.getCreatedBy();

        this.transaction = ticket.getTransaction();
//        this.customer = ticket.getCustomer();
//        this.merchant = ticket.getMerchant();
//        this.event = ticket.getEvent();
//        this.customerMerchant = ticket.getCustomerMerchant();
//        this.config = ticket.getConfig();

        this.createdAt = ticket.getCreatedAt();
        this.updatedAt = ticket.getUpdatedAt();

    }

    public static Ticket toTicket(TicketDto ticketDto) {
        Ticket ticket = new Ticket();
        ticket.setId(ticketDto.getId());
        ticket.setTicketId(ticketDto.getTicketId());
        ticket.setStatus(ticketDto.getStatus());
        ticket.setAmount(ticketDto.getAmount());
        ticket.setName(ticketDto.getName());
        ticket.setCreatedBy(ticketDto.getCreatedBy());

//        ticket.setConfig(ticketDto.getConfig());
//        ticket.setCustomer(ticketDto.getCustomer());
//        ticket.setMerchant(ticketDto.getMerchant());
//        ticket.setCustomerMerchant(ticketDto.getCustomerMerchant());
//        ticket.setEvent(ticketDto.getEvent());

        ticket.setCreatedAt(ticketDto.getCreatedAt());
        ticket.setUpdatedAt(ticketDto.getUpdatedAt());

        return ticket;
    }
}
