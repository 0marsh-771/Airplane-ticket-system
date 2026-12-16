package org.example.msticketairplanesystem.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.msticketairplanesystem.dto.TicketRequestDto;
import org.example.msticketairplanesystem.dto.TicketResponseDto;
import org.example.msticketairplanesystem.exception.*;
import org.example.msticketairplanesystem.mapper.TicketMapper;
import org.example.msticketairplanesystem.repository.SeatRepository;
import org.example.msticketairplanesystem.repository.TicketRepository;
import org.example.msticketairplanesystem.status.TicketStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
@Component
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;
    private final SeatRepository seatRepository;

    public TicketResponseDto getTicketById(Long theId){
        var tempTicket = ticketRepository.findById(theId)
                .orElseThrow(() -> new TicketNotFoundException("Could not find the ticket"));

        var dbTicket = ticketMapper.toDto(tempTicket);

        return dbTicket;
    }

    @Transactional
    public void addTicket(TicketRequestDto dto){
        var seatEntity = seatRepository.findById(1L)
                .orElseThrow(() -> new SeatNotFoundException("Seats are not available"));

        if(seatEntity.getCount() == 0){
            throw new OutOfSeatsException("There are no tickets available for this flight");
        }

        seatEntity.setCount(seatEntity.getCount() - 1);
        seatRepository.save(seatEntity);

        ticketRepository.save(ticketMapper.toEntity(dto));
    }

    @Transactional
    public TicketResponseDto cancelTicket(Long theId){
        var tempTicket = ticketRepository.findById(theId)
                .orElseThrow(() -> new TicketNotFoundException("Could not find the Ticket"));

        if(tempTicket.getStatus() == TicketStatus.CANCELED){
            throw new TicketAlreadyCanceledException("Ticket is already canceled!");
        }

        var today = LocalDate.now();
        var latestCancelationDate = tempTicket.getDeparture_date().minusDays(1);

        if(today.isAfter(latestCancelationDate)){
            throw new CancellationNotAllowed("Cancellation is allowed a least 1 day before the flight");
        }

        BigDecimal refundRate = BigDecimal.valueOf(0.80);
        BigDecimal refundAmount = tempTicket.getPrice()
                .multiply(refundRate)
                .setScale(2, RoundingMode.HALF_UP);

        tempTicket.setStatus(TicketStatus.CANCELED);
        tempTicket.setRefundAmount(refundAmount);

        var savedTicket = ticketRepository.save(tempTicket);
        return ticketMapper.toDto(savedTicket);
    }
}
