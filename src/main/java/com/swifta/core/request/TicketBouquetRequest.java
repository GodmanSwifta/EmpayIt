package com.swifta.core.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketBouquetRequest {

    private long id;

    private String name;

    //private String ticketBouquetId;

    private BigDecimal amount;

    private String eventId;

    private int count;
}
