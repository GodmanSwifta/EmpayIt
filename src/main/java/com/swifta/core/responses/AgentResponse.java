package com.swifta.core.responses;


import com.swifta.core.models.Agent;
import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AgentResponse {
    private long id;
    private String phone;
    private String firstName;
    private String lastName;
    private String userId;

    public AgentResponse(Agent agent) {
        this.id = agent.getId();
        this.phone = agent.getPhone();
        this.firstName= agent.getFirstName();
        this.lastName= agent.getLastName();
        this.userId = agent.getUserId();
    }
}
