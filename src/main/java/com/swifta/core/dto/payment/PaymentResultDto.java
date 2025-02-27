package com.swifta.core.dto.payment;

import com.swifta.core.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResultDto {

    private BigDecimal fee;
    private String message;
    private String paymentRef;
    private String paymentMethod;
    private PaymentStatus paymentStatus;
    private Map<String, String> metadata;
}
