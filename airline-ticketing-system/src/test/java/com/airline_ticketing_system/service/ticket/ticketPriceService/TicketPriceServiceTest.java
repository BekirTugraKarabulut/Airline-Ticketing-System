package com.airline_ticketing_system.service.ticket.ticketPriceService;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.exception.PriceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TicketPriceServiceTest {

    private TicketPriceService ticketPriceService;
    private Flight flight;

    @BeforeEach
    void setUp() {
        ticketPriceService = new TicketPriceService();

        flight = new Flight();
        flight.setBasePrice(new BigDecimal("1000.00"));
        flight.setCapacity(100);
        flight.setSoldSeats(0);
    }

    @Test
    void calculateTicketPrice_shouldReturnBasePrice_whenNoSeatsSold() {

        BigDecimal price = ticketPriceService.calculateTicketPrice(flight);

        assertEquals(0,
                new BigDecimal("1000.00").compareTo(price));
    }

    @Test
    void calculateTicketPrice_shouldIncrease10Percent_whenOccupancyIs10Percent() {

        flight.setSoldSeats(10);

        BigDecimal price = ticketPriceService.calculateTicketPrice(flight);

        assertEquals(0,
                new BigDecimal("1100.00").compareTo(price));
    }

    @Test
    void calculateTicketPrice_shouldIncrease20Percent_whenOccupancyIs20Percent() {

        flight.setSoldSeats(20);

        BigDecimal price = ticketPriceService.calculateTicketPrice(flight);

        assertEquals(0,
                new BigDecimal("1210.00").compareTo(price));
    }

    @Test
    void calculateTicketPrice_shouldIncreaseFiveTimes_whenOccupancyIs50Percent() {

        flight.setSoldSeats(50);

        BigDecimal price = ticketPriceService.calculateTicketPrice(flight);

        assertEquals(0,
                new BigDecimal("1610.51").compareTo(price));
    }

    @Test
    void calculateTicketPrice_shouldIncreaseTenTimes_whenFlightIsFull() {

        flight.setSoldSeats(100);

        BigDecimal price = ticketPriceService.calculateTicketPrice(flight);

        assertEquals(0,
                new BigDecimal("2593.74").compareTo(price));
    }

    @Test
    void calculateTicketPrice_shouldThrowPriceException_whenBasePriceIsZero() {

        flight.setBasePrice(BigDecimal.ZERO);

        assertThrows(
                PriceException.class,
                () -> ticketPriceService.calculateTicketPrice(flight)
        );
    }

    @Test
    void calculateTicketPrice_shouldThrowPriceException_whenCapacityIsZero() {

        flight.setCapacity(0);

        assertThrows(
                PriceException.class,
                () -> ticketPriceService.calculateTicketPrice(flight)
        );
    }

    @Test
    void calculateTicketPrice_shouldThrowPriceException_whenSoldSeatsIsNegative() {

        flight.setSoldSeats(-1);

        assertThrows(
                PriceException.class,
                () -> ticketPriceService.calculateTicketPrice(flight)
        );
    }
}