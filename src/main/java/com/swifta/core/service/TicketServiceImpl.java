package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.TicketDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.models.Ticket;
import com.swifta.core.repository.MerchantRepository;
import com.swifta.core.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class TicketServiceImpl implements TicketService{

    private final TicketRepository ticketRepository;

    @Override
    public TicketDto save(TicketDto ticketDto) {
        Ticket ticket = ticketRepository.save(TicketDto.toTicket(ticketDto));
        ticket.setTicketId(IdConfig.generateTicketId());
        return new TicketDto(ticket);
    }

    @Override
    public TicketDto findById(long id) {
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ticket", "id", id));
        return new TicketDto(ticket);
    }

    @Override
    public TicketDto findByTicketId(String ticketId) {
        Ticket ticket = ticketRepository.findByTicketId(ticketId).orElseThrow(() -> new ResourceNotFoundException("Ticket", "ticketId", ticketId));
        return new TicketDto(ticket);
    }

    @Override
    public void save(List<Ticket> ticketList) {
        ticketRepository.saveAll(ticketList);
    }

    @Override
    public List<TicketDto> findAll() {
        List<Ticket> ticketList = ticketRepository.findAll();
        List<TicketDto> ticketDtoList = new ArrayList<>();
        ticketList.stream().forEach(x -> {
            ticketDtoList.add(new TicketDto(x));
        });
        return ticketDtoList;
    }

    @Override
    public TicketDto update(String ticketId, TicketDto ticketDto) {
        TicketDto ticketDtoExist = findByTicketId(ticketId);
        ticketDto.setId(ticketDtoExist.getId());
        return save(ticketDto);
    }
}
