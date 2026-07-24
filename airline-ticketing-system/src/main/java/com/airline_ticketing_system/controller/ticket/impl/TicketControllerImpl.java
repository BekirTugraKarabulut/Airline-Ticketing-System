package com.airline_ticketing_system.controller.ticket.impl;

import com.airline_ticketing_system.controller.ticket.TicketController;
import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;
import com.airline_ticketing_system.service.ticket.TicketService;
import com.airline_ticketing_system.service.ticket.ticketCancelled.TicketCancelledService;
import com.airline_ticketing_system.service.ticket.ticketNumberSearch.TicketNumberSearchService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import static com.airline_ticketing_system.config.RestApis.*;

@RestController
@RequestMapping(SYSTEM)
@Tag(name = "Ticket Process", description = "Controller for managing tickets in the airline ticketing system")
public class TicketControllerImpl implements TicketController {

    private final TicketService ticketService;
    private final TicketNumberSearchService ticketNumberSearchService;
    private final TicketCancelledService ticketCancelledService;

    public TicketControllerImpl(TicketService ticketService, TicketNumberSearchService ticketNumberSearchService, TicketCancelledService ticketCancelledService) {
        this.ticketService = ticketService;
        this.ticketNumberSearchService = ticketNumberSearchService;
        this.ticketCancelledService = ticketCancelledService;
    }

    @PostMapping(TICKET_CREATE)
    @Override
    public DtoTicket createTicket(@Valid @RequestBody DtoTicketRequest dtoTicketRequest) {
        return ticketService.createTicket(dtoTicketRequest);
    }

    @GetMapping(TICKET_BY_TICKET_NUMBER)
    public DtoTicket getTicketByTicketNumber(@PathVariable(name = "ticketNumber" , required = true) String ticketNumber){
        return ticketNumberSearchService.getTicketByTicketNumber(ticketNumber);
    }

    @DeleteMapping(DELETE_TICKET)
    public void cancelTicket(@PathVariable(name = "ticketNumber" , required = true) String ticketNumber){
        ticketCancelledService.cancelTicket(ticketNumber);
    }

}
