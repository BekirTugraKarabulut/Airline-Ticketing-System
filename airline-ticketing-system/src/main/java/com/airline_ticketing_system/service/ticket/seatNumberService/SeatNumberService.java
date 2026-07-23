package com.airline_ticketing_system.service.ticket.seatNumberService;

import com.airline_ticketing_system.entity.Flight;
import org.springframework.stereotype.Service;

@Service
public class SeatNumberService {

    public String generateSeatNumber(Flight flight) {

        if (flight == null) {
            throw new IllegalArgumentException("Flight must not be null");
        }

        if (flight.getCapacity() <= 0) {
            throw new IllegalArgumentException("Flight capacity must be greater than zero");
        }

        if (flight.getSoldSeats() < 0) {
            throw new IllegalArgumentException("Sold seats cannot be negative");
        }

        if (flight.getSoldSeats() >= flight.getCapacity()) {
            throw new IllegalArgumentException("There are no available seats on this flight");
        }

        return "ST-" + (flight.getSoldSeats() + 1);
    }

}
