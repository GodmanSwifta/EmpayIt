package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.TicketBouquetDto;
import com.swifta.core.errors.AppException;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.repository.TicketBouquetRepository;
import com.swifta.core.request.TicketBouquetRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketBouquetServiceImpl implements TicketBouquetService {

    private final TicketBouquetRepository bouquetRepository;

    @Override
    public TicketBouquetDto save(TicketBouquetDto ticketBouquetDto) {
        TicketBouquet ticketBouquet = bouquetRepository.save(TicketBouquetDto.toTicketBouquet(ticketBouquetDto));
        return new TicketBouquetDto(ticketBouquet);
    }

    @Override
    public List<TicketBouquetDto> saveAll(List<TicketBouquetDto> ticketBouquetDtoList) {
        List<TicketBouquetDto> ticketBouquetDtoList1 = new ArrayList<>();
        for (TicketBouquetDto ticketBouquetDto : ticketBouquetDtoList) {
            ticketBouquetDto.setTicketBouquetId(generateTicketBouquetId());
            ticketBouquetDtoList1.add(save(ticketBouquetDto));
        }
        return ticketBouquetDtoList1;
    }

    public String generateTicketBouquetId() {
        return IdConfig.generateBouquetId();
    }

    @Override
    public TicketBouquetDto findById(long id) {
        TicketBouquet ticketBouquet = bouquetRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "id", id));
        return new TicketBouquetDto(ticketBouquet);
    }

    @Override
    public TicketBouquetDto findByTicketBouquetId(String ticketBouquetId) {
        return new TicketBouquetDto(getTicketBouquet(ticketBouquetId));
    }

    @Override
    public TicketBouquet getTicketBouquet(String ticketBouquetId) {
        return bouquetRepository.findByTicketBouquetId(ticketBouquetId)
                .orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "ticketConfigId", ticketBouquetId));
    }

    @Override
    public List<TicketBouquetDto> findAll() {
        List<TicketBouquet> ticketBouquetList = bouquetRepository.findAll();
        return ticketBouquetList.stream()
                .map(TicketBouquetDto::new)
                .toList();
    }

    @Override
    public TicketBouquetDto update(String ticketConfigId, TicketBouquetDto ticketBouquetDto) {
        TicketBouquetDto ticketBouquetDtoExist = findByTicketBouquetId(ticketConfigId);
        ticketBouquetDto.setId(ticketBouquetDtoExist.getId());
        return save(ticketBouquetDto);
    }

    @Override
    public void reserveTickets(int ticketCount, TicketBouquet bouquet) {
        var tempSoldTicketCount = bouquet.getSoldTicketCount() + ticketCount + bouquet.getReservedTicketCount();
        if (tempSoldTicketCount > bouquet.getMaxTicketCount()) {
            var ticketsLeft = bouquet.getMaxTicketCount() - bouquet.getSoldTicketCount();
            if (ticketsLeft == 0) {
                throw new BadRequestException("No tickets left");
            }
            throw new BadRequestException(String.format("Only %s tickets left", ticketsLeft));
        }
        bouquet.setReservedTicketCount(bouquet.getReservedTicketCount() + ticketCount);
        bouquetRepository.save(bouquet);
    }

    @Override
    public void unReserveTickets(int ticketCount, TicketBouquet bouquet) {
        if (bouquet.getReservedTicketCount() < ticketCount) {
            throw new AppException("An error occured, cannot un-reserve tickets");
        }
        bouquet.setReservedTicketCount(bouquet.getReservedTicketCount() - ticketCount);
        bouquetRepository.save(bouquet);
    }

    @Override
    public List<TicketBouquetDto> createTicketBouquet(EventDto eventDto, List<TicketBouquetRequest> ticketBouquetRequestList) {
        List<TicketBouquetDto> ticketBouquetDtoList = new ArrayList<>();
        for (TicketBouquetRequest ticketBouquetRequest : ticketBouquetRequestList) {
            TicketBouquetDto ticketBouquetDto = new TicketBouquetDto(ticketBouquetRequest);
            ticketBouquetDto.setEvent(eventDto);
            ticketBouquetDtoList.add(ticketBouquetDto);
        }
        return saveAll(ticketBouquetDtoList);
    }


    @Override
    public List<TicketBouquet> findByEventId(String eventId) {
        return bouquetRepository.findByEvent_EventId(eventId);
    }
}
