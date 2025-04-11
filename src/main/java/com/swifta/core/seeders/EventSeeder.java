package com.swifta.core.seeders;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.TicketBouquetDto;
import com.swifta.core.enums.EventType;
import com.swifta.core.repository.EventRepository;
import com.swifta.core.repository.MerchantRepository;
import com.swifta.core.ro.MerchantRequest;
import com.swifta.core.service.EventService;
import com.swifta.core.service.MerchantService;
import com.swifta.core.service.TicketBouquetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventSeeder implements CommandLineRunner, Ordered {
    private final EventService eventService;
    private final EventRepository eventRepository;
    private final TicketBouquetService ticketBouquetService;

    private final MerchantService merchantService;
    private final MerchantRepository merchantRepository;
    @Value("${root.email}")
    private String rootEmail;


    @Override
    public void run(String... args) {
        String merchantId = "rootmerchantId001";
        createRootEvent(merchantId);
    }

    private void createRootEvent(String merchantId) {
        String eventId = "rooteventId001";
        boolean isEmpty = this.eventRepository.count() == 0;

        if (!isEmpty) {
            return;
        }
        var event = eventService.save(EventDto.builder()
                .eventId(eventId)
                .dateTime(Timestamp.valueOf(LocalDateTime.now().plusDays(2)).toString())
                .location("Some location")
                .numberOfTicket(100)
                .name("The Sample Event")
                .merchantId(merchantId)
                .createdBy(rootEmail)
                .type(EventType.TRANSPORT.name())
                .dateTime("2025-03-21 12:30:00")
                .build());

        createBouquets(event);
    }

    private void createBouquets(EventDto event) {
        ticketBouquetService.saveAll(List.of(
                TicketBouquetDto.builder()
                        .event(event)
                        .name("Regular")
                        .amount(new BigDecimal("50"))
                        .ticketBouquetId("regularTicket001")
                        .build(),
                TicketBouquetDto.builder()
                        .event(event)
                        .name("VIP")
                        .amount(new BigDecimal("150"))
                        .ticketBouquetId("vipTicket001")
                        .build()
        ));
    }

    private String createRootMerchant() {
        String merchantId = "rootmerchantId001";
        boolean isEmpty = this.merchantRepository.count() == 0;

        if (!isEmpty) {
            return merchantRepository.findByMerchantId(merchantId)
                    .orElseThrow(() -> new RuntimeException("Merchant not found"))
                    .getMerchantId();
        }

//        MerchantDto merchantDto = merchantService.createMerchant(MerchantDto.builder()
//                .merchantId(merchantId)
//                .name("Root Merchant Enterprises")
//                .email(rootEmail)
//                .active(true)
//                .build());
//
//        return merchantDto.getMerchantId();

        MerchantRequest merchantRequest = new MerchantRequest();
        merchantRequest.setEmail(rootEmail);
        merchantRequest.setName("Root Merchant Enterprises");
        merchantRequest.setActive(true);
        merchantRequest.setMerchantId(merchantId);
//        merchantRequest.setType();
//        merchantRequest.setPhone();
//        merchantRequest.setRole();
        return merchantService.createMerchant(merchantRequest).getMerchantId();
    }

    @Override
    public int getOrder() {
        return 4;
    }
}

