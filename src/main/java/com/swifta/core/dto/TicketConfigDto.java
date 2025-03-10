package com.swifta.core.dto;

import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.ro.TicketConfigRo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketConfigDto {

    private long id;

    private String name;

    private String ticketConfigId;

    private BigDecimal amount;

    private int status;

    private EventDto event;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public TicketConfigDto(TicketBouquet ticketBouquet) {
        this.id = ticketBouquet.getId();
        this.ticketConfigId = ticketBouquet.getTicketBouquetId();
        this.status = ticketBouquet.getStatus();
        this.name = ticketBouquet.getName();
        this.createdAt = ticketBouquet.getCreatedAt();
        this.updatedAt = ticketBouquet.getUpdatedAt();
        this.amount = ticketBouquet.getAmount();
    }

    public TicketConfigDto(TicketConfigRo ticketConfigRo) {
//        this.id = ticketBouquet.getId();
//        this.status = ticketBouquet.getStatus();
        this.ticketConfigId = IdConfig.generateBouquetId();
        this.name = ticketConfigRo.getName();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.amount = ticketConfigRo.getAmount();
    }

    public static TicketBouquet toTicketConfig(TicketConfigDto ticketConfigDto) {
        TicketBouquet ticketBouquet = new TicketBouquet();
        ticketBouquet.setId(ticketConfigDto.getId());
        ticketBouquet.setTicketBouquetId(ticketConfigDto.getTicketConfigId());
        ticketBouquet.setStatus(ticketConfigDto.getStatus());
        ticketBouquet.setAmount(ticketConfigDto.getAmount());
        ticketBouquet.setName(ticketConfigDto.getName());
        ticketBouquet.setCreatedAt(ticketConfigDto.getCreatedAt());
        ticketBouquet.setUpdatedAt(ticketConfigDto.getUpdatedAt());
        ticketBouquet.setEvent(EventDto.toEvent(ticketConfigDto.getEvent()));

        return ticketBouquet;
    }
}
