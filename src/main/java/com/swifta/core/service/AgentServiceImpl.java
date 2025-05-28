package com.swifta.core.service;

import com.swifta.core.dto.AgentDto;
import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import com.swifta.core.repository.AgentRepository;
import com.swifta.core.repository.ClientRepository;
import com.swifta.core.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AgentServiceImpl extends ClientServiceImpl<AgentDto, Agent> implements AgentService{
    private final AgentRepository agentRepository;
    public ClientRepository getRepository() {
        return agentRepository;
    }

    @Override
    public AgentDto save(AgentDto agentDto) {
        Optional<Agent> optionalAgent = agentRepository.findByPhone(agentDto.getPhone());
        if (!optionalAgent.isPresent())
            throw new ResourceNotFoundException("Agent", "Phone", agentDto.getPhone());
        agentDto = super.save(agentDto);
        return agentDto;
    }

    @Override
    public List<AgentDto> findAllByCreatedBy(AdminUser adminUser) {
        List<Agent> agentList = agentRepository.findAllByCreatedBy(adminUser);
        List<AgentDto> agentDtoList = new ArrayList<>();
        agentList.forEach(x -> {
            agentDtoList.add(new AgentDto());
        });
        return agentDtoList;
    }
}
