package com.swifta.core.dto;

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

    public AgentDto(Agent agent) {
        this.setId(agent.getId());
        this.setUserId(agent.getUserId());
        this.setPhone(agent.getPhone());
        this.setActive(agent.isActive());
        this.setDeleted(agent.getDeleted());
        this.setToken(agent.getToken());
    }

    public AgentDto(AgentRequest agentRequest) {
        this.setPhone(agentRequest.getPhone());
        this.setFirstName(agentRequest.getFirstName());
        this.setLastName(agentRequest.getLastName());
    }

    public Agent toAgent(AgentDto agentDto) {
        Agent agent = new Agent();
        agent.setPhone(agentDto.getPhone());
        agent.setId(agentDto.getId());
        agent.setUserId(agentDto.getUserId());
        agent.setActive(agentDto.isActive());
        agent.setDeleted(agentDto.getDeleted());
        agent.setToken(agentDto.getToken());
        return agent;
    }
}
