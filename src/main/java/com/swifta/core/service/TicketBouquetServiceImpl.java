package com.swifta.core.service;

import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.errors.AppException;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.repository.TicketBouquetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketBouquetServiceImpl implements TicketBouquetService {

    private final TicketBouquetRepository bouquetRepository;

    @Override
    public TicketConfigDto save(TicketConfigDto ticketConfigDto) {
        TicketBouquet ticketBouquet = bouquetRepository.save(TicketConfigDto.toTicketConfig(ticketConfigDto));
        return new TicketConfigDto(ticketBouquet);
    }

    @Override
    public List<TicketConfigDto> saveAll(List<TicketConfigDto> ticketConfigDtoList) {
        List<TicketConfigDto> ticketConfigDtoList1 = new ArrayList<>();
        for(TicketConfigDto ticketConfigDto : ticketConfigDtoList) {
            ticketConfigDtoList1.add(save(ticketConfigDto));
        }
        return ticketConfigDtoList1;
    }

    @Override
    public TicketConfigDto findById(long id) {
        TicketBouquet ticketBouquet = bouquetRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "id", id));
        return new TicketConfigDto(ticketBouquet);
    }

    @Override
    public TicketConfigDto findByTicketConfigId(String ticketConfigId) {
        return new TicketConfigDto(getTicketConfig(ticketConfigId));
    }

    @Override
    public TicketBouquet getTicketConfig(String ticketConfigId) {
        return bouquetRepository.findByTicketBouquetId(ticketConfigId)
                .orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "ticketConfigId", ticketConfigId));
    }

    @Override
    public List<TicketConfigDto> findAll() {
        List<TicketBouquet> ticketBouquetList = bouquetRepository.findAll();
        return ticketBouquetList.stream()
                .map(TicketConfigDto::new)
                .toList();
    }

    @Override
    public TicketConfigDto update(String ticketConfigId, TicketConfigDto ticketConfigDto) {
        TicketConfigDto ticketConfigDtoExist = findByTicketConfigId(ticketConfigId);
        ticketConfigDto.setId(ticketConfigDtoExist.getId());
        return save(ticketConfigDto);
    }

    @Override
    public void reserveTickets(int ticketCount, TicketBouquet bouquet) {
        var tempSoldTicketCount = bouquet.getSoldTicketCount() + ticketCount + bouquet.getReservedTicketCount();
        if (tempSoldTicketCount > bouquet.getMaxTicketCount()) {
            var ticketsLeft = bouquet.getMaxTicketCount() - bouquet.getSoldTicketCount();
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
}
