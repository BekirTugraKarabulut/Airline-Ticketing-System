package com.airline_ticketing_system.service.ticket.seatNumberService;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SeatNumberServiceTest {

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private SeatNumberService seatNumberService;

    private Flight flight;

    @BeforeEach
    void setUp() {
        flight = new Flight();
        flight.setId(1L);
        flight.setCapacity(5);
    }

    @Test
    void generateSeatNumber_shouldReturnFirstSeat_whenNoSeatsAreSold() {

        when(ticketRepository.findAllByFlightId(1L))
                .thenReturn(List.of());

        String result = seatNumberService.generateSeatNumber(flight);

        assertEquals("ST-1", result);

        verify(ticketRepository).findAllByFlightId(1L);
    }

    @Test
    void generateSeatNumber_shouldReturnSecondSeat_whenFirstSeatIsSold() {

        Ticket ticket = new Ticket();
        ticket.setSeatNumber("ST-1");

        when(ticketRepository.findAllByFlightId(1L))
                .thenReturn(List.of(ticket));

        String result = seatNumberService.generateSeatNumber(flight);

        assertEquals("ST-2", result);

        verify(ticketRepository).findAllByFlightId(1L);
    }

    @Test
    void generateSeatNumber_shouldReturnMissingSeat_whenMiddleSeatIsAvailable() {

        Ticket t1 = new Ticket();
        t1.setSeatNumber("ST-1");

        Ticket t2 = new Ticket();
        t2.setSeatNumber("ST-2");

        Ticket t3 = new Ticket();
        t3.setSeatNumber("ST-4");

        when(ticketRepository.findAllByFlightId(1L))
                .thenReturn(List.of(t1, t2, t3));

        String result = seatNumberService.generateSeatNumber(flight);

        assertEquals("ST-3", result);

        verify(ticketRepository).findAllByFlightId(1L);
    }

    @Test
    void generateSeatNumber_shouldThrowFlightException_whenFlightIsFull() {

        Ticket t1 = new Ticket();
        t1.setSeatNumber("ST-1");

        Ticket t2 = new Ticket();
        t2.setSeatNumber("ST-2");

        Ticket t3 = new Ticket();
        t3.setSeatNumber("ST-3");

        Ticket t4 = new Ticket();
        t4.setSeatNumber("ST-4");

        Ticket t5 = new Ticket();
        t5.setSeatNumber("ST-5");

        when(ticketRepository.findAllByFlightId(1L))
                .thenReturn(List.of(t1, t2, t3, t4, t5));

        assertThrows(
                FlightException.class,
                () -> seatNumberService.generateSeatNumber(flight)
        );

        verify(ticketRepository).findAllByFlightId(1L);
    }

    @Test
    void generateSeatNumber_shouldThrowFlightException_whenFlightIsNull() {

        assertThrows(
                FlightException.class,
                () -> seatNumberService.generateSeatNumber(null)
        );

        verify(ticketRepository, never())
                .findAllByFlightId(anyLong());
    }
}