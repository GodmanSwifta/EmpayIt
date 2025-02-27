package com.swifta.core.event;

import com.swifta.core.enums.PaymentStatus;
import com.swifta.core.models.TicketBouquet;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentEvent {
    private String msisdn;
    private int ticketCount;
    private BigDecimal amount;
    private String customerName;
    private TicketBouquet bouquet;
    private String transactionReference;
    private PaymentStatus paymentStatus;
}
