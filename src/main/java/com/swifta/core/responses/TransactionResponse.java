package com.swifta.core.responses;

import com.swifta.core.enums.PaymentStatus;
import com.swifta.core.models.Transaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {
    private String transactionId;
    private String eventName;
    private String eventId;
    private String customerName;
    private BigDecimal amount;
    private PaymentStatus paymentStatus;

    public TransactionResponse(Transaction transaction) {
        var event = transaction.getEvent();
        this.transactionId = transaction.getTransactionId();
        this.eventName = event.getName();
        this.eventId = event.getEventId();
        this.customerName = transaction.getCustomerName();
        this.amount = transaction.getAmount();
        this.paymentStatus = transaction.getPaymentStatus();
    }
}
