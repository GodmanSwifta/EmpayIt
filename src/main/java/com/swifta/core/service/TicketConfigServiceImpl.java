package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Event;
import com.swifta.core.models.TicketConfig;
import com.swifta.core.repository.TicketConfigRepository;
import com.swifta.core.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class TicketConfigServiceImpl implements TicketConfigService {

    private final TicketConfigRepository ticketConfigRepository;

    @Override
    public TicketConfigDto save(TicketConfigDto ticketConfigDto) {
        TicketConfig ticketConfig = ticketConfigRepository.save(TicketConfigDto.toTicketConfig(ticketConfigDto));
        return new TicketConfigDto(ticketConfig);
    }

    @Override
    public TicketConfigDto findById(long id) {
        TicketConfig ticketConfig = ticketConfigRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "id", id));
        return new TicketConfigDto(ticketConfig);
    }

    @Override
    public TicketConfigDto findByTicketConfigId(String ticketConfigId) {
        TicketConfig ticketConfig = ticketConfigRepository.findByTicketConfigId(ticketConfigId).orElseThrow(() -> new ResourceNotFoundException("TicketConfig", "ticketConfigId", ticketConfigId));
        return new TicketConfigDto(ticketConfig);
    }

    @Override
    public List<TicketConfigDto> findAll() {
        List<TicketConfig> ticketConfigList = ticketConfigRepository.findAll();
        List<TicketConfigDto> ticketConfigDtoList = new ArrayList<>();
        ticketConfigList.stream().forEach(x -> {
            ticketConfigDtoList.add(new TicketConfigDto(x));
        });
        return ticketConfigDtoList;
    }

    @Override
    public TicketConfigDto update(String ticketConfigId, TicketConfigDto ticketConfigDto) {
        TicketConfigDto ticketConfigDtoExist = findByTicketConfigId(ticketConfigId);
        ticketConfigDto.setId(ticketConfigDtoExist.getId());
        return save(ticketConfigDto);
    }
}
