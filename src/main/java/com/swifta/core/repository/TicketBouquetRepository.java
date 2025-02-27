package com.swifta.core.repository;

import com.swifta.core.models.TicketBouquet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketBouquetRepository extends JpaRepository<TicketBouquet, Long> {
    Optional<TicketBouquet> findByTicketConfigId(String ticketConfigId);
}
