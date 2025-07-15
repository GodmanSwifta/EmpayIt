package com.swifta.core.dto;

import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import com.swifta.core.request.AgentRequest;
import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Setter
@Getter
@AllArgsConstructor
public class AgentDto extends ClientDto{

    private AdminUserDto createdBy;

    public AgentDto(Agent agent) {
        this.setId(agent.getId());
        this.setFirstName(agent.getFirstName());
        this.setLastName(agent.getLastName());
        this.setUserId(agent.getUserId());
        this.setPhone(agent.getPhone());
        this.setActive(agent.isActive());
        this.setDeleted(agent.getDeleted());
        this.setToken(agent.getToken());
        this.setCreatedBy(new AdminUserDto(agent.getCreatedBy()));
    }

    public AgentDto(AgentRequest agentRequest) {
        this.setPhone(agentRequest.getPhone());
        this.setFirstName(agentRequest.getFirstName());
        this.setLastName(agentRequest.getLastName());
    }

    public static Agent toAgent(AgentDto agentDto) {
        Agent agent = new Agent();
        agent.setFirstName(agentDto.getFirstName());
        agent.setLastName(agentDto.getLastName());
        agent.setPhone(agentDto.getPhone());
        agent.setId(agentDto.getId());
        agent.setUserId(agentDto.getUserId());
        agent.setActive(agentDto.isActive());
        agent.setDeleted(agentDto.getDeleted());
        agent.setToken(agentDto.getToken());
        agent.setCreatedBy(AdminUserDto.toAdminUser(agentDto.getCreatedBy()));
        return agent;
    }
}
