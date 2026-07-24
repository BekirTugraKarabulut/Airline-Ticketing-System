package com.airline_ticketing_system.service.ticket.ticketNumberService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketNumberServiceTest {

    private TicketNumberService ticketNumberService;

    @BeforeEach
    void setUp() {
        ticketNumberService = new TicketNumberService();
    }

    @Test
    void generateTicket_shouldStartWithTktPrefix() {

        String ticketNumber = ticketNumberService.generateTicket();

        assertTrue(ticketNumber.startsWith("TKT-"));
    }

    @Test
    void generateTicket_shouldHaveLengthOfTwelveCharacters() {

        String ticketNumber = ticketNumberService.generateTicket();

        assertEquals(12, ticketNumber.length());
    }

    @Test
    void generateTicket_shouldGenerateDifferentTicketNumbers() {

        String first = ticketNumberService.generateTicket();
        String second = ticketNumberService.generateTicket();

        assertNotEquals(first, second);
    }

    @Test
    void generateTicket_shouldContainOnlyUppercaseLettersAndDigitsAfterPrefix() {

        String ticketNumber = ticketNumberService.generateTicket();

        assertTrue(ticketNumber.matches("^TKT-[A-Z0-9]{8}$"));
    }
}