package com.airline_ticketing_system.service.ticket.impl;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.exception.TcknException;
import com.airline_ticketing_system.repository.TicketRepository;
import com.airline_ticketing_system.service.ticket.convertToDto.ConvertToDtoTicket;
import com.airline_ticketing_system.service.ticket.creditCardService.CreditCardService;
import com.airline_ticketing_system.service.ticket.flightByDb.FlightByDbService;
import com.airline_ticketing_system.service.ticket.seatNumberService.SeatNumberService;
import com.airline_ticketing_system.service.ticket.tcknProcess.TcknProcessService;
import com.airline_ticketing_system.service.ticket.ticketNumberService.TicketNumberService;
import com.airline_ticketing_system.service.ticket.ticketPriceService.TicketPriceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceImplTest {

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private FlightByDbService flightByDbService;

    @Mock
    private TcknProcessService tcknProcessService;

    @Mock
    private CreditCardService creditCardService;

    @Mock
    private TicketPriceService ticketPriceService;

    @Mock
    private SeatNumberService seatNumberService;

    @Mock
    private TicketNumberService ticketNumberService;

    @Mock
    private ConvertToDtoTicket convertToDtoTicket;

    @InjectMocks
    private TicketServiceImpl ticketService;

    private DtoTicketRequest dtoTicketRequest;
    private Flight flight;
    private DtoTicket expectedDtoTicket;

    @BeforeEach
    void setUp() {

        dtoTicketRequest = new DtoTicketRequest();
        dtoTicketRequest.setFlightId(1L);
        dtoTicketRequest.setTckn("10000000146");
        dtoTicketRequest.setPassengerName("Bekir");
        dtoTicketRequest.setPassengerSurname("Karabulut");
        dtoTicketRequest.setCreditCardNumber("4221161122330005");

        flight = new Flight();
        flight.setId(1L);
        flight.setCapacity(100);
        flight.setSoldSeats(20);
        flight.setBasePrice(new BigDecimal("1000.00"));

        expectedDtoTicket = new DtoTicket();
    }

    @Test
    void createTicket_shouldCreateTicketSuccessfully() {

        when(flightByDbService.findTicketByFlightId(1L))
                .thenReturn(flight);

        when(tcknProcessService.processTckn("10000000146"))
                .thenReturn(true);

        when(ticketPriceService.calculateTicketPrice(flight))
                .thenReturn(new BigDecimal("1200.00"));

        when(seatNumberService.generateSeatNumber(flight))
                .thenReturn("21");

        when(ticketNumberService.generateTicket())
                .thenReturn("TICKET-12345");

        when(creditCardService.normalizeAndMarkProcess(
                "4221161122330005"
        )).thenReturn("422116******0005");

        when(ticketRepository.save(any(Ticket.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        when(convertToDtoTicket.getTicket(any(Ticket.class), eq(flight)))
                .thenReturn(expectedDtoTicket);

        DtoTicket result =
                ticketService.createTicket(dtoTicketRequest);

        assertNotNull(result);
        assertSame(expectedDtoTicket, result);

        ArgumentCaptor<Ticket> ticketCaptor =
                ArgumentCaptor.forClass(Ticket.class);

        verify(ticketRepository).save(ticketCaptor.capture());

        Ticket savedTicket = ticketCaptor.getValue();

        assertEquals(flight, savedTicket.getFlight());
        assertEquals("10000000146", savedTicket.getTckn());
        assertEquals("Bekir", savedTicket.getPassengerName());
        assertEquals("Karabulut", savedTicket.getPassengerSurname());
        assertEquals(
                "422116******0005",
                savedTicket.getMaskedCreditCardNumber()
        );
        assertEquals("21", savedTicket.getSeatNumber());
        assertEquals("TICKET-12345", savedTicket.getTicketNumber());

        assertEquals(
                0,
                new BigDecimal("1200.00")
                        .compareTo(savedTicket.getPrice())
        );

        assertNotNull(savedTicket.getPurchaseDate());

        assertEquals(21, flight.getSoldSeats());

        verify(flightByDbService).findTicketByFlightId(1L);
        verify(tcknProcessService).processTckn("10000000146");
        verify(ticketPriceService).calculateTicketPrice(flight);
        verify(seatNumberService).generateSeatNumber(flight);
        verify(ticketNumberService).generateTicket();

        verify(creditCardService).normalizeAndMarkProcess(
                "4221161122330005"
        );

        verify(convertToDtoTicket).getTicket(any(Ticket.class), eq(flight));
    }

    @Test
    void createTicket_shouldThrowFlightException_whenFlightIsFull() {

        flight.setCapacity(100);
        flight.setSoldSeats(100);

        when(flightByDbService.findTicketByFlightId(1L))
                .thenReturn(flight);

        FlightException exception = assertThrows(
                FlightException.class,
                () -> ticketService.createTicket(dtoTicketRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("100"));

        verify(flightByDbService).findTicketByFlightId(1L);

        verify(tcknProcessService, never())
                .processTckn(anyString());

        verify(ticketPriceService, never())
                .calculateTicketPrice(any(Flight.class));

        verify(seatNumberService, never())
                .generateSeatNumber(any(Flight.class));

        verify(ticketNumberService, never())
                .generateTicket();

        verify(creditCardService, never())
                .normalizeAndMarkProcess(anyString());

        verify(ticketRepository, never())
                .save(any(Ticket.class));

        verify(convertToDtoTicket, never())
                .getTicket(any(Ticket.class), any(Flight.class));

        assertEquals(100, flight.getSoldSeats());
    }

    @Test
    void createTicket_shouldThrowTcknException_whenTcknIsInvalid() {

        when(flightByDbService.findTicketByFlightId(1L))
                .thenReturn(flight);

        when(tcknProcessService.processTckn("10000000146"))
                .thenReturn(false);

        TcknException exception = assertThrows(
                TcknException.class,
                () -> ticketService.createTicket(dtoTicketRequest)
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage().contains("10000000146")
        );

        verify(flightByDbService).findTicketByFlightId(1L);
        verify(tcknProcessService).processTckn("10000000146");

        verify(ticketPriceService, never())
                .calculateTicketPrice(any(Flight.class));

        verify(seatNumberService, never())
                .generateSeatNumber(any(Flight.class));

        verify(ticketNumberService, never())
                .generateTicket();

        verify(creditCardService, never())
                .normalizeAndMarkProcess(anyString());

        verify(ticketRepository, never())
                .save(any(Ticket.class));

        verify(convertToDtoTicket, never())
                .getTicket(any(Ticket.class), any(Flight.class));

        assertEquals(20, flight.getSoldSeats());
    }
}