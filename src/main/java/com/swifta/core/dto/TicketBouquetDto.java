package com.swifta.core.dto;


import com.swifta.core.models.TicketBouquet;
import com.swifta.core.request.TicketBouquetRequest;
import lombok.*;
import java.time.format.DateTimeFormatter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketBouquetDto {

    private long id;

    private String name;

    private String ticketBouquetId;

    private BigDecimal amount;

    private int maxTicketCount;

    private int status;

    private EventDto event;

    private String createdAt;

    private String updatedAt;

    public TicketBouquetDto(TicketBouquet ticketBouquet) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.id = ticketBouquet.getId();
        this.ticketBouquetId = ticketBouquet.getTicketBouquetId();
        this.status = ticketBouquet.getStatus();
        this.name = ticketBouquet.getName();
        this.createdAt = ticketBouquet.getCreatedAt().format(dtf);
        this.updatedAt = ticketBouquet.getUpdatedAt().format(dtf);
        this.amount = ticketBouquet.getAmount();
    }

    public TicketBouquetDto(TicketBouquetRequest ticketBouquetRequest) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.name = ticketBouquetRequest.getName();
        this.createdAt = LocalDateTime.now().format(dtf);
        this.updatedAt = LocalDateTime.now().format(dtf);
        this.amount = ticketBouquetRequest.getAmount();
        this.maxTicketCount = ticketBouquetRequest.getCount();
    }

    public static TicketBouquet toTicketBouquet(TicketBouquetDto ticketBouquetDto) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        TicketBouquet ticketBouquet = new TicketBouquet();
        ticketBouquet.setId(ticketBouquetDto.getId());
        ticketBouquet.setTicketBouquetId(ticketBouquetDto.getTicketBouquetId());
        ticketBouquet.setStatus(ticketBouquetDto.getStatus());
        ticketBouquet.setAmount(ticketBouquetDto.getAmount());
        ticketBouquet.setMaxTicketCount(ticketBouquetDto.getMaxTicketCount());
        ticketBouquet.setName(ticketBouquetDto.getName());
        ticketBouquet.setCreatedAt(ticketBouquetDto.getCreatedAt() != null ? LocalDateTime.parse(ticketBouquetDto.getCreatedAt(), dtf) : null);
        ticketBouquet.setUpdatedAt(ticketBouquetDto.getUpdatedAt() != null ? LocalDateTime.parse(ticketBouquetDto.getUpdatedAt(), dtf) : null);
        ticketBouquet.setEvent(EventDto.toEvent(ticketBouquetDto.getEvent()));

        return ticketBouquet;
    }
}
