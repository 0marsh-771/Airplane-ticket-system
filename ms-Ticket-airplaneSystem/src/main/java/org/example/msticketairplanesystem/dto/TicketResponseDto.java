package org.example.msticketairplanesystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msticketairplanesystem.status.TicketStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TicketResponseDto {
    private Long id;
    private String departure_country;
    private String arrival_country;
    private BigDecimal price;
    private LocalDate departure_date;
    private LocalDate arrival_date;
    private BigDecimal refundAmount;
    private TicketStatus status;
}
