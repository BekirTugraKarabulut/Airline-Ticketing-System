package com.airline_ticketing_system.service.ticket.convertToDto;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Ticket;
import org.springframework.stereotype.Service;

@Service
public class ConvertToDtoTicket {

    public DtoTicket getTicket(Ticket ticket , Flight flight ) {

        return DtoTicket.builder()
                .airlineName(flight.getAirline().getName())
                .airlineCode(flight.getAirline().getCode())
                .departureAirport(flight.getRoute().getDepartureAirport().getAirportName())
                .arrivalAirport(flight.getRoute().getArrivalAirport().getAirportName())
                .departureTime(flight.getDepartureTime())
                .arrivalTime(flight.getArrivalTime())
                .tckn(ticket.getTckn())
                .passengerName(ticket.getPassengerName())
                .passengerSurname(ticket.getPassengerSurname())
                .ticketNumber(ticket.getTicketNumber())
                .seatNumber(ticket.getSeatNumber())
                .price(ticket.getPrice())
                .maskedCreditCardNumber(ticket.getMaskedCreditCardNumber())
                .purchaseDate(ticket.getPurchaseDate())
                .build();
    }
}
