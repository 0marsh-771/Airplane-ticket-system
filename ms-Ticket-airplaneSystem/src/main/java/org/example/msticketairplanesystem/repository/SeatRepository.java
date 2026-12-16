package org.example.msticketairplanesystem.repository;

import org.example.msticketairplanesystem.entity.SeatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface SeatRepository extends JpaRepository<SeatEntity, Long> {
}
