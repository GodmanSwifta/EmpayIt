package com.swifta.core.dto.payment;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDto {

    private String pin;
    private String msisdn;
    private String narration;
    private String reference;
    private BigDecimal amount;
}
