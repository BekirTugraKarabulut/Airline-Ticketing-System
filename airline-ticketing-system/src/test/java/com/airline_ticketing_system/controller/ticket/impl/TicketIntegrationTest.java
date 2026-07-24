package com.airline_ticketing_system.controller.ticket.impl;

import com.airline_ticketing_system.dto.DtoTicket;
import com.airline_ticketing_system.dto.DtoTicketRequest;
import com.airline_ticketing_system.service.ticket.TicketService;
import com.airline_ticketing_system.service.ticket.ticketCancelled.TicketCancelledService;
import com.airline_ticketing_system.service.ticket.ticketNumberSearch.TicketNumberSearchService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.airline_ticketing_system.config.RestApis.DELETE_TICKET;
import static com.airline_ticketing_system.config.RestApis.SYSTEM;
import static com.airline_ticketing_system.config.RestApis.TICKET_BY_TICKET_NUMBER;
import static com.airline_ticketing_system.config.RestApis.TICKET_CREATE;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TicketControllerImpl.class)
@ContextConfiguration(classes = TicketControllerImpl.class)
class TicketControllerImplIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TicketService ticketService;

    @MockitoBean
    private TicketNumberSearchService ticketNumberSearchService;

    @MockitoBean
    private TicketCancelledService ticketCancelledService;

    @Test
    void createTicket_shouldReturnCreatedTicket() throws Exception {

        DtoTicket response = createTicketResponse();

        when(ticketService.createTicket(any(DtoTicketRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post(SYSTEM + TICKET_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "flightId": 1,
                                          "tckn": "10000000146",
                                          "passengerName": "Bekir",
                                          "passengerSurname": "Karabulut",
                                          "creditCardNumber": "4221161122330005",
                                          "creditCardDate": "12/28",
                                          "cvv": "123"
                                        }
                                        """)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.airlineName")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$.airlineCode")
                        .value("THY"))
                .andExpect(jsonPath("$.departureAirport")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$.arrivalAirport")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$.tckn")
                        .value("10000000146"))
                .andExpect(jsonPath("$.passengerName")
                        .value("Bekir"))
                .andExpect(jsonPath("$.passengerSurname")
                        .value("Karabulut"))
                .andExpect(jsonPath("$.ticketNumber")
                        .value("TICKET-12345"))
                .andExpect(jsonPath("$.seatNumber")
                        .value("ST-1"))
                .andExpect(jsonPath("$.price")
                        .value(1000.00))
                .andExpect(jsonPath("$.maskedCreditCardNumber")
                        .value("422116******0005"));

        verify(ticketService)
                .createTicket(any(DtoTicketRequest.class));
    }

    @Test
    void getTicketByTicketNumber_shouldReturnTicket() throws Exception {

        String ticketNumber = "TICKET-12345";

        DtoTicket response = createTicketResponse();

        when(ticketNumberSearchService
                .getTicketByTicketNumber(ticketNumber))
                .thenReturn(response);

        mockMvc.perform(
                        get(
                                SYSTEM + TICKET_BY_TICKET_NUMBER,
                                ticketNumber
                        )
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.airlineName")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$.airlineCode")
                        .value("THY"))
                .andExpect(jsonPath("$.departureAirport")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$.arrivalAirport")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$.tckn")
                        .value("10000000146"))
                .andExpect(jsonPath("$.passengerName")
                        .value("Bekir"))
                .andExpect(jsonPath("$.passengerSurname")
                        .value("Karabulut"))
                .andExpect(jsonPath("$.ticketNumber")
                        .value(ticketNumber))
                .andExpect(jsonPath("$.seatNumber")
                        .value("ST-1"))
                .andExpect(jsonPath("$.price")
                        .value(1000.00))
                .andExpect(jsonPath("$.maskedCreditCardNumber")
                        .value("422116******0005"));

        verify(ticketNumberSearchService)
                .getTicketByTicketNumber(ticketNumber);
    }

    @Test
    void cancelTicket_shouldReturnOk() throws Exception {

        String ticketNumber = "TICKET-12345";

        mockMvc.perform(
                        delete(
                                SYSTEM + DELETE_TICKET,
                                ticketNumber
                        )
                )
                .andExpect(status().isOk());

        verify(ticketCancelledService)
                .cancelTicket(ticketNumber);
    }

    @Test
    void createTicket_shouldReturnBadRequest_whenRequestIsInvalid()
            throws Exception {

        String invalidRequest = """
                {
                  "flightId": null,
                  "tckn": "",
                  "passengerName": "",
                  "passengerSurname": "",
                  "creditCardNumber": "",
                  "expirationDate": "",
                  "cvv": ""
                }
                """;

        mockMvc.perform(
                        post(SYSTEM + TICKET_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest)
                )
                .andExpect(status().isBadRequest());

        verify(ticketService, never())
                .createTicket(any(DtoTicketRequest.class));
    }

    @Test
    void createTicket_shouldReturnBadRequest_whenRequestBodyIsMissing()
            throws Exception {

        mockMvc.perform(
                        post(SYSTEM + TICKET_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isBadRequest());

        verify(ticketService, never())
                .createTicket(any(DtoTicketRequest.class));
    }

    private DtoTicket createTicketResponse() {

        DtoTicket response = new DtoTicket();

        response.setAirlineName("Turkish Airlines");
        response.setAirlineCode("THY");
        response.setDepartureAirport("Istanbul Airport");
        response.setArrivalAirport("Esenboga Airport");
        response.setTckn("10000000146");
        response.setPassengerName("Bekir");
        response.setPassengerSurname("Karabulut");
        response.setTicketNumber("TICKET-12345");
        response.setSeatNumber("ST-1");
        response.setPrice(new BigDecimal("1000.00"));
        response.setMaskedCreditCardNumber("422116******0005");

        response.setPurchaseDate(
                LocalDateTime.of(2026, 7, 24, 19, 0)
        );

        response.setDepartureTime(
                LocalDateTime.of(2026, 8, 1, 10, 0)
        );

        response.setArrivalTime(
                LocalDateTime.of(2026, 8, 1, 11, 30)
        );

        return response;
    }
}