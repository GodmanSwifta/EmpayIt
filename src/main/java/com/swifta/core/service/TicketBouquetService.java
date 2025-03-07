package com.swifta.core.service;


import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.models.TicketBouquet;

import java.util.List;

public interface TicketBouquetService {
    TicketConfigDto save(TicketConfigDto ticketConfigDto);
    List<TicketConfigDto> saveAll(List<TicketConfigDto> ticketConfigDtoList);
    TicketConfigDto findById(long id);

    TicketConfigDto findByTicketConfigId(String ticketConfigId);

    TicketBouquet getTicketConfig(String ticketConfigId);

    List<TicketConfigDto> findAll();

    TicketConfigDto update(String id, TicketConfigDto ticketConfigDto);

    void reserveTickets(int ticketCount, TicketBouquet bouquet);

    void unReserveTickets(int ticketCount, TicketBouquet bouquet);
}
