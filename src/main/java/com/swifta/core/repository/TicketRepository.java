package com.swifta.core.repository;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.enums.TicketStatus;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.models.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByTicketId(String ticketId);
    List<Ticket> findByCustomer_PhoneAndStatus(String phone, TicketStatus status);



}
