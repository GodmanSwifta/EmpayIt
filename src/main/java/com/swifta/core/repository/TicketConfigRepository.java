package com.swifta.core.repository;

import com.swifta.core.models.TicketConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketConfigRepository extends JpaRepository<TicketConfig, Long> {
    Optional<TicketConfig> findByTicketConfigId(String ticketConfigId);
}
