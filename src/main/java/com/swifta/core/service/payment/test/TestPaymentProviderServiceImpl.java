package com.swifta.core.service.payment.test;

import com.swifta.core.dto.payment.PaymentRequestDto;
import com.swifta.core.dto.payment.PaymentResultDto;
import com.swifta.core.enums.PaymentStatus;
import com.swifta.core.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestPaymentProviderServiceImpl implements PaymentService {

    @Override
    public String getProvider() {
        return "test";
    }

    @Override
    public PaymentResultDto makePayment(PaymentRequestDto dto) {
        return PaymentResultDto.builder()
                .fee(BigDecimal.ZERO)
                .paymentMethod("momo")
                .paymentRef(String.valueOf(UUID.randomUUID()))
                .paymentStatus(dto.getNarration().contains("fail") ? PaymentStatus.FAILED : PaymentStatus.SUCCESSFUL)
                .message("Payment Successful")
                .build();
    }
}
