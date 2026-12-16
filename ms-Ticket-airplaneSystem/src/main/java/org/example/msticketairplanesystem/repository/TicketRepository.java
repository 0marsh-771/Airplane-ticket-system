package org.example.msticketairplanesystem.repository;

import org.example.msticketairplanesystem.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
}
