package com.swifta.core.service.payment;

import com.swifta.core.dto.payment.PaymentRequestDto;
import com.swifta.core.dto.payment.PaymentResultDto;

public interface PaymentService {
    String getProvider();

    PaymentResultDto makePayment(PaymentRequestDto dto);
}
