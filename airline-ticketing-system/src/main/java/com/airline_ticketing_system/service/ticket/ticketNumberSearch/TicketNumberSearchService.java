package com.airline_ticketing_system.service.ticket.ticketNumberSearch;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TicketNumberSearchService {

    private final TicketRepository ticketRepository;

    public TicketNumberSearchService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public DtoTicket getTicketByTicketNumber(String ticketNumber) {

        Optional<Ticket> ticket = ticketRepository.findByTicketNumber(ticketNumber);

        if (ticket.isPresent()) {
            DtoTicket dtoTicket = new DtoTicket();
            dtoTicket.setAirlineName(ticket.get().getFlight().getAirline().getName());
            dtoTicket.setAirlineCode(ticket.get().getFlight().getAirline().getCode());
            dtoTicket.setDepartureAirport(ticket.get().getFlight().getRoute().getDepartureAirport().getAirportName());
            dtoTicket.setArrivalAirport(ticket.get().getFlight().getRoute().getArrivalAirport().getAirportName());
            dtoTicket.setDepartureTime(ticket.get().getFlight().getDepartureTime());
            dtoTicket.setArrivalTime(ticket.get().getFlight().getArrivalTime());
            dtoTicket.setTckn(ticket.get().getTckn());
            dtoTicket.setPassengerName(ticket.get().getPassengerName());
            dtoTicket.setPassengerSurname(ticket.get().getPassengerSurname());
            dtoTicket.setTicketNumber(ticket.get().getTicketNumber());
            dtoTicket.setSeatNumber(ticket.get().getSeatNumber());
            dtoTicket.setPrice(ticket.get().getPrice());
            dtoTicket.setMaskedCreditCardNumber(ticket.get().getMaskedCreditCardNumber());
            dtoTicket.setPurchaseDate(ticket.get().getPurchaseDate());
            return dtoTicket;
        }else{
            throw new RuntimeException("Ticket not found with ticket number: " + ticketNumber);
        }
    }
}
