package com.swifta.core.service;


import com.swifta.core.dto.TicketConfigDto;

import java.util.List;

public interface TicketConfigService {
    TicketConfigDto save(TicketConfigDto ticketConfigDto);
    TicketConfigDto findById(long id);

    TicketConfigDto findByTicketConfigId(String ticketConfigId);

    List<TicketConfigDto> findAll();

    TicketConfigDto update(String id, TicketConfigDto ticketConfigDto);
}
