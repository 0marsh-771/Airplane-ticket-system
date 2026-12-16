package org.example.msticketairplanesystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msticketairplanesystem.status.TicketStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "tickets")
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String departure_country;
    private String arrival_country;
    private BigDecimal price;
    private LocalDate departure_date;
    private LocalDate arrival_date;
    private BigDecimal refundAmount;
    @Enumerated(EnumType.STRING)
    private TicketStatus status;
}
