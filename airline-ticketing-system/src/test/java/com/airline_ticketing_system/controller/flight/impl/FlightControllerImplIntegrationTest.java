package com.airline_ticketing_system.controller.flight.impl;

import com.airline_ticketing_system.dto.DtoFlight;
import com.airline_ticketing_system.dto.DtoFlightRequest;
import com.airline_ticketing_system.service.flight.FlightService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.airline_ticketing_system.config.RestApis.FLIGHT_ALL;
import static com.airline_ticketing_system.config.RestApis.FLIGHT_CREATE;
import static com.airline_ticketing_system.config.RestApis.SYSTEM;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FlightControllerImpl.class)
@ContextConfiguration(classes = FlightControllerImpl.class)
class FlightControllerImplIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FlightService flightService;

    @Test
    void createFlight_shouldReturnCreatedFlight() throws Exception {

        DtoFlight response = DtoFlight.builder()
                .id(1L)
                .airlineName("Turkish Airlines")
                .departureAirportName("Istanbul Airport")
                .arrivalAirportName("Esenboga Airport")
                .departureTime(
                        LocalDateTime.of(2026, 8, 10, 10, 0)
                )
                .arrivalTime(
                        LocalDateTime.of(2026, 8, 10, 11, 15)
                )
                .capacity(180)
                .basePrice(new BigDecimal("1500.00"))
                .soldSeats(0)
                .build();

        when(flightService.createFlight(any(DtoFlightRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post(SYSTEM + FLIGHT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "id": 1,
                                          "airlineId": 1,
                                          "routeId": 1,
                                          "departureTime": "2026-08-10T10:00:00",
                                          "arrivalTime": "2026-08-10T11:15:00",
                                          "capacity": 180,
                                          "basePrice": 1500.00
                                        }
                                        """)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.airlineName")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$.departureAirportName")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$.arrivalAirportName")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$.departureTime")
                        .value("2026-08-10T10:00:00"))
                .andExpect(jsonPath("$.arrivalTime")
                        .value("2026-08-10T11:15:00"))
                .andExpect(jsonPath("$.capacity").value(180))
                .andExpect(jsonPath("$.basePrice").value(1500.00))
                .andExpect(jsonPath("$.soldSeats").value(0));

        verify(flightService)
                .createFlight(any(DtoFlightRequest.class));
    }

    @Test
    void getAllFlights_shouldReturnFlightList() throws Exception {

        DtoFlight firstFlight = DtoFlight.builder()
                .id(1L)
                .airlineName("Turkish Airlines")
                .departureAirportName("Istanbul Airport")
                .arrivalAirportName("Esenboga Airport")
                .departureTime(
                        LocalDateTime.of(2026, 8, 10, 10, 0)
                )
                .arrivalTime(
                        LocalDateTime.of(2026, 8, 10, 11, 15)
                )
                .capacity(180)
                .basePrice(new BigDecimal("1500.00"))
                .soldSeats(10)
                .build();

        DtoFlight secondFlight = DtoFlight.builder()
                .id(2L)
                .airlineName("Pegasus Airlines")
                .departureAirportName("Sabiha Gokcen Airport")
                .arrivalAirportName("Adnan Menderes Airport")
                .departureTime(
                        LocalDateTime.of(2026, 8, 11, 14, 30)
                )
                .arrivalTime(
                        LocalDateTime.of(2026, 8, 11, 15, 40)
                )
                .capacity(200)
                .basePrice(new BigDecimal("1200.00"))
                .soldSeats(20)
                .build();

        when(flightService.getAllFlights())
                .thenReturn(List.of(firstFlight, secondFlight));

        mockMvc.perform(
                        get(SYSTEM + FLIGHT_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].airlineName")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$[0].departureAirportName")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$[0].arrivalAirportName")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$[0].departureTime")
                        .value("2026-08-10T10:00:00"))
                .andExpect(jsonPath("$[0].arrivalTime")
                        .value("2026-08-10T11:15:00"))
                .andExpect(jsonPath("$[0].capacity").value(180))
                .andExpect(jsonPath("$[0].basePrice").value(1500.00))
                .andExpect(jsonPath("$[0].soldSeats").value(10))

                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].airlineName")
                        .value("Pegasus Airlines"))
                .andExpect(jsonPath("$[1].departureAirportName")
                        .value("Sabiha Gokcen Airport"))
                .andExpect(jsonPath("$[1].arrivalAirportName")
                        .value("Adnan Menderes Airport"))
                .andExpect(jsonPath("$[1].departureTime")
                        .value("2026-08-11T14:30:00"))
                .andExpect(jsonPath("$[1].arrivalTime")
                        .value("2026-08-11T15:40:00"))
                .andExpect(jsonPath("$[1].capacity").value(200))
                .andExpect(jsonPath("$[1].basePrice").value(1200.00))
                .andExpect(jsonPath("$[1].soldSeats").value(20));

        verify(flightService).getAllFlights();
    }

    @Test
    void getAllFlights_shouldReturnEmptyList() throws Exception {

        when(flightService.getAllFlights())
                .thenReturn(List.of());

        mockMvc.perform(
                        get(SYSTEM + FLIGHT_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(0));

        verify(flightService).getAllFlights();
    }

    @Test
    void createFlight_shouldReturnBadRequest_whenRequestIsInvalid()
            throws Exception {

        String invalidRequest = """
                {
                  "id": null,
                  "airlineId": null,
                  "routeId": null,
                  "departureTime": null,
                  "arrivalTime": null,
                  "capacity": 0,
                  "basePrice": -100
                }
                """;

        mockMvc.perform(
                        post(SYSTEM + FLIGHT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest)
                )
                .andExpect(status().isBadRequest());

        verify(flightService, never())
                .createFlight(any(DtoFlightRequest.class));
    }

    @Test
    void createFlight_shouldReturnBadRequest_whenRequestBodyIsMissing()
            throws Exception {

        mockMvc.perform(
                        post(SYSTEM + FLIGHT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isBadRequest());

        verify(flightService, never())
                .createFlight(any(DtoFlightRequest.class));
    }
}

