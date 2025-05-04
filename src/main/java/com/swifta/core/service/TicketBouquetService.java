package com.swifta.core.service;


import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.TicketBouquetDto;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.request.TicketBouquetRequest;

import java.util.List;

public interface TicketBouquetService {
    TicketBouquetDto save(TicketBouquetDto ticketBouquetDto);
    List<TicketBouquetDto> saveAll(List<TicketBouquetDto> ticketBouquetDtoList);
    TicketBouquetDto findById(long id);

    TicketBouquetDto findByTicketBouquetId(String ticketBouquetId);

    TicketBouquet getTicketBouquet(String ticketBouquetId);

    List<TicketBouquetDto> findAll();

    TicketBouquetDto update(String id, TicketBouquetDto ticketBouquetDto);

    void reserveTickets(int ticketCount, TicketBouquet bouquet);

    void unReserveTickets(int ticketCount, TicketBouquet bouquet);

    List<TicketBouquetDto> createTicketBouquet(EventDto eventDto, List<TicketBouquetRequest> ticketBouquetRequestList);

    List<TicketBouquet> findByEventId(String eventId);
}
