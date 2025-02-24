package com.swifta.core.dto;

import com.swifta.core.models.Event;
import com.swifta.core.models.TicketConfig;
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
public class TicketConfigDto {

    private long id;

    private String name;

    private String ticketConfigId;

    private double amount;

    private int status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public TicketConfigDto(TicketConfig ticketConfig) {
        this.id = ticketConfig.getId();
        this.ticketConfigId = ticketConfig.getTicketConfigId();
        this.status = ticketConfig.getStatus();
        this.name = ticketConfig.getName();
        this.createdAt = ticketConfig.getCreatedAt();
        this.updatedAt = ticketConfig.getUpdatedAt();
        this.amount = ticketConfig.getAmount();
    }

    public static TicketConfig toTicketConfig(TicketConfigDto ticketConfigDto) {
        TicketConfig ticketConfig = new TicketConfig();
        ticketConfig.setId(ticketConfigDto.getId());
        ticketConfig.setTicketConfigId(ticketConfigDto.getTicketConfigId());
        ticketConfig.setStatus(ticketConfigDto.getStatus());
        ticketConfig.setAmount(ticketConfigDto.getAmount());
        ticketConfig.setName(ticketConfigDto.getName());
        ticketConfig.setCreatedAt(ticketConfigDto.getCreatedAt());
        ticketConfig.setUpdatedAt(ticketConfigDto.getUpdatedAt());

        return ticketConfig;
    }
}
