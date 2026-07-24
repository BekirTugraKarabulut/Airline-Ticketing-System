package com.airline_ticketing_system.service.ticket.ticketCancelled;

import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.exception.TicketException;
import com.airline_ticketing_system.repository.TicketRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TicketCancelledService {

    private final TicketRepository ticketRepository;

    public TicketCancelledService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public void cancelTicket(String ticketNumber){

        Optional<Ticket> ticket = ticketRepository.findByTicketNumber(ticketNumber);

        if(ticket.isPresent()){
            ticketRepository.delete(ticket.get());
            ticket.get().getFlight().setSoldSeats(ticket.get().getFlight().getSoldSeats() - 1);
        }else{
            throw new TicketException(new ErrorMessage(MessageType.TICKET_NOT_FOUND, ticketNumber));
        }

    }
    
}
