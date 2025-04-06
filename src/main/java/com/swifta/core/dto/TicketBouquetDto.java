package com.swifta.core.dto;


import com.swifta.core.models.TicketBouquet;
import com.swifta.core.ro.TicketBouquetRequest;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketBouquetDto {

    private long id;

    private String name;

    private String ticketConfigId;

    private BigDecimal amount;

    private int status;

    private EventDto event;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public TicketBouquetDto(TicketBouquet ticketBouquet) {
        this.id = ticketBouquet.getId();
        this.ticketConfigId = ticketBouquet.getTicketBouquetId();
        this.status = ticketBouquet.getStatus();
        this.name = ticketBouquet.getName();
        this.createdAt = ticketBouquet.getCreatedAt();
        this.updatedAt = ticketBouquet.getUpdatedAt();
        this.amount = ticketBouquet.getAmount();
    }

    public TicketBouquetDto(TicketBouquetRequest ticketBouquetRequest) {
        this.name = ticketBouquetRequest.getName();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.amount = ticketBouquetRequest.getAmount();
    }

    public static TicketBouquet toTicketBouquet(TicketBouquetDto ticketBouquetDto) {
        TicketBouquet ticketBouquet = new TicketBouquet();
        ticketBouquet.setId(ticketBouquetDto.getId());
        ticketBouquet.setTicketBouquetId(ticketBouquetDto.getTicketConfigId());
        ticketBouquet.setStatus(ticketBouquetDto.getStatus());
        ticketBouquet.setAmount(ticketBouquetDto.getAmount());
        ticketBouquet.setName(ticketBouquetDto.getName());
        ticketBouquet.setCreatedAt(ticketBouquetDto.getCreatedAt());
        ticketBouquet.setUpdatedAt(ticketBouquetDto.getUpdatedAt());
        ticketBouquet.setEvent(EventDto.toEvent(ticketBouquetDto.getEvent()));

        return ticketBouquet;
    }
}
