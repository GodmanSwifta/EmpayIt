package com.swifta.core.service.payment;

import com.swifta.core.dto.payment.PaymentIntegrationDto;
import com.swifta.core.dto.payment.PaymentRequestDto;
import com.swifta.core.dto.payment.PaymentResultDto;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceProcessorImpl implements PaymentServiceProcessor {
    private final List<PaymentService> services;
    private final Map<String, PaymentService> serviceMap = new HashMap<>();

    @PostConstruct
    public void setup() {
        services.forEach(service -> serviceMap.put(service.getProvider(), service));
    }

    @Override
    public PaymentResultDto makePayment(PaymentIntegrationDto<PaymentRequestDto> request) {
        return serviceMap.get(request.getProvider()).makePayment(request.getContent());
    }


}
