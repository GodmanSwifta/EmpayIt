package com.swifta.core.ro;

import com.swifta.core.models.TicketBouquet;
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
public class TicketConfigRequest {

    private long id;

    private String name;

    private String ticketConfigId;

    private BigDecimal amount;
}
