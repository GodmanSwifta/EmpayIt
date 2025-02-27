package com.swifta.core.service.payment;

import com.swifta.core.dto.payment.PaymentIntegrationDto;
import com.swifta.core.dto.payment.PaymentRequestDto;
import com.swifta.core.dto.payment.PaymentResultDto;

public interface PaymentServiceProcessor {

    PaymentResultDto makePayment(PaymentIntegrationDto<PaymentRequestDto> request);
}
