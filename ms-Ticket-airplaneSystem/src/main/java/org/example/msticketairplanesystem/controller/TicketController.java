package org.example.msticketairplanesystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.msticketairplanesystem.dto.TicketRequestDto;
import org.example.msticketairplanesystem.dto.TicketResponseDto;
import org.example.msticketairplanesystem.service.TicketService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @GetMapping("/{theId}")
    public TicketResponseDto getTicketById(@PathVariable Long theId){
        return ticketService.getTicketById(theId);
    }

    @PostMapping
    public void addTicket(@RequestBody TicketRequestDto dto){
        ticketService.addTicket(dto);
    }

    @PostMapping("/cancelTicket/{theId}")
    public TicketResponseDto cancelTicket(@PathVariable Long theId){
        return ticketService.cancelTicket(theId);
    }
}
