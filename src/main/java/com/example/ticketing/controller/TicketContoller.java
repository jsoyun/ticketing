package com.example.ticketing.controller;

import com.example.ticketing.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketContoller {

    private final TicketService ticketService;

    @PostMapping("/{concertId}")
    public String reserve(@PathVariable Long concertId, String userId){
        return ticketService.reserveTicket(concertId, userId);
    }
}
