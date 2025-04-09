package com.swifta.core.repository;

import com.swifta.core.enums.EventType;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {
    Optional<Event> findByEventId(String eventId);

    Optional<Event> findByType(EventType type);
}
