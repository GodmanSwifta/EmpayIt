package com.swifta.core.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InitiatePaymentRequest {

    @NotEmpty(message = "Transaction Id is required")
    private String transactionId;
    @NotEmpty(message = "Payment PIN is required")
    private String paymentPin;
}
