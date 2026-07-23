package com.airline_ticketing_system.service.ticket.ticketPriceService;

import com.airline_ticketing_system.entity.Flight;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TicketPriceService {

    public BigDecimal calculateTicketPrice(Flight flight) {

        if(flight == null || flight.getBasePrice() == null || flight.getBasePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Flight and base price must not be null, and base price must be greater than zero");
        }

        if(flight.getCapacity() <= 0){
            throw new IllegalArgumentException("Flight capacity must be greater than zero");
        }

        if (flight.getSoldSeats() < 0) {
            throw new IllegalArgumentException("Sold seats cannot be negative");
        }

        int numberOfSteps = (flight.getSoldSeats() * 10) / flight.getCapacity();
        BigDecimal price = flight.getBasePrice();

        for (int i = 0; i < numberOfSteps; i++) {
            price = price.multiply(BigDecimal.valueOf(1.10));
        }

        return price.setScale(2, RoundingMode.HALF_UP);
    }

}
