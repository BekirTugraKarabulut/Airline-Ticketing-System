package com.airline_ticketing_system.service.ticket;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;

public interface TicketService {

    DtoTicket createTicket(DtoTicketRequest dtoTicketRequest);

}
