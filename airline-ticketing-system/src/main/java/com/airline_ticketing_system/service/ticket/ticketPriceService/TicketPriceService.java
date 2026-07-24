package com.airline_ticketing_system.service.ticket.ticketPriceService;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.exception.PriceException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TicketPriceService {

    public BigDecimal calculateTicketPrice(Flight flight) {

        if(flight == null || flight.getBasePrice() == null || flight.getBasePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PriceException(new ErrorMessage(MessageType.FLIGHT_BASE_BIGGER_THAN_ZERO , flight.getBasePrice().toString()));
        }

        if(flight.getCapacity() <= 0){
            throw new PriceException(new ErrorMessage(MessageType.FLIGHT_CAPACITY_BIGGER_THAN_ZERO , flight.getCapacity().toString()));
        }

        if (flight.getSoldSeats() < 0) {
            throw new PriceException(new ErrorMessage(MessageType.FLIGHT_SOLD_SEATS_NOT_NEGATIVE , flight.getSoldSeats().toString()));
        }

        int numberOfSteps = (flight.getSoldSeats() * 10) / flight.getCapacity();
        BigDecimal price = flight.getBasePrice();

        for (int i = 0; i < numberOfSteps; i++) {
            price = price.multiply(BigDecimal.valueOf(1.10));
        }

        return price.setScale(2, RoundingMode.HALF_UP);
    }

}
