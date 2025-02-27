package com.swifta.core.responses;

import com.swifta.core.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InitiatePaymentResponse {
    private String transactionId;
    private PaymentStatus paymentStatus;
}
