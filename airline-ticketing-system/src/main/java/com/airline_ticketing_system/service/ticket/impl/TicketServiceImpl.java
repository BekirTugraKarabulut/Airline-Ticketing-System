package com.airline_ticketing_system.service.ticket.impl;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Ticket;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.exception.TcknException;
import com.airline_ticketing_system.repository.TicketRepository;
import com.airline_ticketing_system.service.ticket.TicketService;
import com.airline_ticketing_system.service.ticket.convertToDto.ConvertToDtoTicket;
import com.airline_ticketing_system.service.ticket.creditCardService.CreditCardService;
import com.airline_ticketing_system.service.ticket.flightByDb.FlightByDbService;
import com.airline_ticketing_system.service.ticket.ticketNumberService.TicketNumberService;
import com.airline_ticketing_system.service.ticket.seatNumberService.SeatNumberService;
import com.airline_ticketing_system.service.ticket.tcknProcess.TcknProcessService;
import com.airline_ticketing_system.service.ticket.ticketPriceService.TicketPriceService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final FlightByDbService flightByDbService;
    private final TcknProcessService tcknProcessService;
    private final CreditCardService creditCardService;
    private final TicketPriceService ticketPriceService;
    private final SeatNumberService seatNumberService;
    private final TicketNumberService ticketNumberService;
    private final ConvertToDtoTicket convertToDtoTicket;

    public TicketServiceImpl(TicketRepository ticketRepository, FlightByDbService flightByDbService, TcknProcessService tcknProcessService, CreditCardService creditCardService, TicketPriceService ticketPriceService, SeatNumberService seatNumberService, TicketNumberService ticketNumberService, ConvertToDtoTicket convertToDtoTicket) {
        this.ticketRepository = ticketRepository;
        this.flightByDbService = flightByDbService;
        this.tcknProcessService = tcknProcessService;
        this.creditCardService = creditCardService;
        this.ticketPriceService = ticketPriceService;
        this.seatNumberService = seatNumberService;
        this.ticketNumberService = ticketNumberService;
        this.convertToDtoTicket = convertToDtoTicket;
    }

    @Transactional
    @Override
    public DtoTicket createTicket(DtoTicketRequest dtoTicketRequest) {

        Flight flight = flightByDbService.findTicketByFlightId(dtoTicketRequest.getFlightId());

        if(flight.getSoldSeats() >= flight.getCapacity()){
            throw new FlightException(new ErrorMessage(MessageType.FLIGHT_FULL , flight.getCapacity().toString()));
        }

        if(!tcknProcessService.processTckn(dtoTicketRequest.getTckn())){
            throw new TcknException(new ErrorMessage(MessageType.TCKN_INVALID , dtoTicketRequest.getTckn()));
        }

        BigDecimal ticketPrice = ticketPriceService.calculateTicketPrice(flight);
        String seatNumber = seatNumberService.generateSeatNumber(flight);
        String ticketNumber = ticketNumberService.generateTicket();

        Ticket ticket = Ticket.builder()
                .flight(flight)
                .tckn(dtoTicketRequest.getTckn())
                .passengerName(dtoTicketRequest.getPassengerName())
                .passengerSurname(dtoTicketRequest.getPassengerSurname())
                .maskedCreditCardNumber(creditCardService.normalizeAndMarkProcess(dtoTicketRequest.getCreditCardNumber()))
                .seatNumber(seatNumber)
                .ticketNumber(ticketNumber)
                .price(ticketPrice)
                .purchaseDate(LocalDateTime.now())
                .build();

        Ticket savedTicket = ticketRepository.save(ticket);
        flight.setSoldSeats(flight.getSoldSeats() + 1);

        return convertToDtoTicket.getTicket(savedTicket , flight);
    }

}
