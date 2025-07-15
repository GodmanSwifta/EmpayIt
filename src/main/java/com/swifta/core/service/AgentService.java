package com.swifta.core.service;

import com.swifta.core.dto.AgentDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;

import java.util.List;

public interface AgentService {
    public AgentDto save(AgentDto customer);

    public AgentDto findById(long id);

    public AgentDto findByPhone(String phone);

    public List<AgentDto> findAll();

    public void deleteById(long id);

    public AgentDto update(String userId, AgentDto agentDto);

    public AgentDto findByUserId(String userId);

    Agent getByUserId(String userId);

//    Agent getByPhone(String phone);

    public List<AgentDto> findAllByCreatedBy(AdminUser adminUser);
}
