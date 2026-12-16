package org.example.airplaneticketsystem.client;

import org.example.airplaneticketsystem.dto.TicketResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ticket-server", url = "http://localhost:9091/v1/tickets")
public interface TicketClient {

    @GetMapping("/{theId}")
    TicketResponseDto getTicketById(@PathVariable Long theId);
}
