package com.airline_ticketing_system.controller.ticket;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;

public interface TicketController {

    DtoTicket createTicket(DtoTicketRequest dtoTicketRequest);

}
