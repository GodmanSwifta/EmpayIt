package com.swifta.core.dto;

import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Setter
@Getter
@AllArgsConstructor
public class AgentDto extends ClientDto{

    public AgentDto(Agent agent) {
        super(agent);
    }

    public Agent toAgent(AgentDto agentDto) {
        Agent agent = (Agent) super.toClient(agentDto);
        return agent;
    }
}
