package com.swifta.core.service;

import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;

import java.util.List;

public interface AgentService {
    public Agent save(Agent customer);
    public Agent findById(long id);
    public Agent findByPhone(String phone);
    public List<Agent> findAll();
    public void deleteById(long id);

    public List<Agent> findAllByCreatedBy(AdminUser adminUser);
}
