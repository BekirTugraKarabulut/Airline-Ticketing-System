package com.airline_ticketing_system.service.ticket.ticketNumberSearch;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.exception.TcknException;
import com.airline_ticketing_system.exception.TicketException;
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
            return DtoTicket.builder()
                    .airlineName(ticket.get().getFlight().getAirline().getName())
                    .airlineCode(ticket.get().getFlight().getAirline().getCode())
                    .departureAirport(ticket.get().getFlight().getRoute().getDepartureAirport().getAirportName())
                    .arrivalAirport(ticket.get().getFlight().getRoute().getArrivalAirport().getAirportName())
                    .departureTime(ticket.get().getFlight().getDepartureTime())
                    .arrivalTime(ticket.get().getFlight().getArrivalTime())
                    .tckn(ticket.get().getTckn())
                    .passengerName(ticket.get().getPassengerName())
                    .passengerSurname(ticket.get().getPassengerSurname())
                    .ticketNumber(ticket.get().getTicketNumber())
                    .seatNumber(ticket.get().getSeatNumber())
                    .price(ticket.get().getPrice())
                    .maskedCreditCardNumber(ticket.get().getMaskedCreditCardNumber())
                    .purchaseDate(ticket.get().getPurchaseDate())
                    .build();
        }else{
            throw new TicketException(new ErrorMessage(MessageType.TICKET_NOT_FOUND, ticketNumber));
        }
    }
}
