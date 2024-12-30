package com.swifta.core.repository;

import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends ClientRepository<Agent> {
    List<Agent> findAllByCreatedBy(AdminUser adminUser);
}
