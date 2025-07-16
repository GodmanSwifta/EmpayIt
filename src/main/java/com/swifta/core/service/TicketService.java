package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.TicketDto;
import com.swifta.core.models.Ticket;

import java.util.List;

public interface TicketService {
    TicketDto save(TicketDto ticketDto);
    TicketDto findById(long id);
    List<TicketDto> findAll();

    TicketDto update(String ticketId, TicketDto ticketDto);

    TicketDto findByTicketId(String ticketId);

    void save(List<Ticket> ticketList);
}
