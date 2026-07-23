package com.airline_ticketing_system.service.ticket.ticketNumberService;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TicketNumberService {

    public String generateTicket(){

        String ticketNumber = UUID.randomUUID().toString();

        return "TKT-" + ticketNumber.substring(0, 8).toUpperCase();

    }

}
