package com.airline_ticketing_system.service.ticket.convertToDto;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.entity.Airline;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Route;
import com.airline_ticketing_system.entity.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ConvertToDtoTicketTest {

    private ConvertToDtoTicket convertToDtoTicket;

    private Ticket ticket;
    private Flight flight;

    @BeforeEach
    void setUp() {

        convertToDtoTicket = new ConvertToDtoTicket();

        Airline airline = new Airline();
        airline.setName("Turkish Airlines");
        airline.setCode("THY");

        Airport departureAirport = new Airport();
        departureAirport.setAirportName("Istanbul Airport");

        Airport arrivalAirport = new Airport();
        arrivalAirport.setAirportName("Ankara Esenboga");

        Route route = new Route();
        route.setDepartureAirport(departureAirport);
        route.setArrivalAirport(arrivalAirport);

        flight = new Flight();
        flight.setAirline(airline);
        flight.setRoute(route);
        flight.setDepartureTime(LocalDateTime.of(2026, 8, 1, 10, 0));
        flight.setArrivalTime(LocalDateTime.of(2026, 8, 1, 11, 30));

        ticket = Ticket.builder()
                .tckn("10000000146")
                .passengerName("Bekir")
                .passengerSurname("Karabulut")
                .ticketNumber("TKT-ABC12345")
                .seatNumber("ST-15")
                .price(new BigDecimal("1500.00"))
                .maskedCreditCardNumber("422116******0005")
                .purchaseDate(LocalDateTime.of(2026, 7, 24, 12, 0))
                .build();
    }

    @Test
    void getTicket_shouldMapAllFieldsCorrectly() {

        DtoTicket dto = convertToDtoTicket.getTicket(ticket, flight);

        assertNotNull(dto);

        assertEquals("Turkish Airlines", dto.getAirlineName());
        assertEquals("THY", dto.getAirlineCode());

        assertEquals("Istanbul Airport", dto.getDepartureAirport());
        assertEquals("Ankara Esenboga", dto.getArrivalAirport());

        assertEquals(flight.getDepartureTime(), dto.getDepartureTime());
        assertEquals(flight.getArrivalTime(), dto.getArrivalTime());

        assertEquals(ticket.getTckn(), dto.getTckn());
        assertEquals(ticket.getPassengerName(), dto.getPassengerName());
        assertEquals(ticket.getPassengerSurname(), dto.getPassengerSurname());

        assertEquals(ticket.getTicketNumber(), dto.getTicketNumber());
        assertEquals(ticket.getSeatNumber(), dto.getSeatNumber());

        assertEquals(
                0,
                ticket.getPrice().compareTo(dto.getPrice())
        );

        assertEquals(
                ticket.getMaskedCreditCardNumber(),
                dto.getMaskedCreditCardNumber()
        );

        assertEquals(
                ticket.getPurchaseDate(),
                dto.getPurchaseDate()
        );
    }

    @Test
    void getTicket_shouldReturnDtoTicket() {

        DtoTicket dto = convertToDtoTicket.getTicket(ticket, flight);

        assertNotNull(dto);
        assertInstanceOf(DtoTicket.class, dto);
    }
}