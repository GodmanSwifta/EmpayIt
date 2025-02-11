package com.swifta.core.dto;

import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AgentDto extends ClientDto{

    public AgentDto(Agent agent) {
        super(agent);
    }

    public Agent toAgent(AgentDto agentDto) {
        Agent agent = (Agent) super.toClient(agentDto);
        return agent;
    }
}
