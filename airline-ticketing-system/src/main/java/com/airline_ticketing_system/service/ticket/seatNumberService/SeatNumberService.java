package com.airline_ticketing_system.service.ticket.seatNumberService;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SeatNumberService {

    private final TicketRepository ticketRepository;

    public SeatNumberService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public String generateSeatNumber(Flight flight) {

        if (flight == null) {
            throw new FlightException(new ErrorMessage(MessageType.FLIGHT_NULL , "Flight cannot be null."));
        }

        List<Ticket> tickets =
                ticketRepository.findAllByFlightId(flight.getId());

        Set<String> soldSeats = tickets.stream()
                .map(Ticket::getSeatNumber)
                .collect(Collectors.toSet());

        for (int seat = 1; seat <= flight.getCapacity(); seat++) {

            String seatNumber = "ST-" + seat;

            if (!soldSeats.contains(seatNumber)) {
                return seatNumber;
            }
        }

        throw new FlightException(new ErrorMessage(MessageType.NO_SEAT_FOUND_FOR_FLIGHT , flight.getId().toString()));
    }
}
