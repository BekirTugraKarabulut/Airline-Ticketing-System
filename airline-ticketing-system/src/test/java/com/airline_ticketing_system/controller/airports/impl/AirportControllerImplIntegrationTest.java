package com.airline_ticketing_system.controller.airports.impl;

import com.airline_ticketing_system.dto.DtoAirport;
import com.airline_ticketing_system.dto.DtoAirportRequest;
import com.airline_ticketing_system.service.airports.AirportService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static com.airline_ticketing_system.config.RestApis.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AirportControllerImpl.class)
@ContextConfiguration(classes = AirportControllerImpl.class)
class AirportControllerImplIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AirportService airportService;

    @Test
    void createAirport_shouldReturnCreatedAirport() throws Exception {

        DtoAirport response = new DtoAirport();
        response.setId(1L);
        response.setAirportName("Istanbul Airport");
        response.setCountry("Turkey");
        response.setCity("Istanbul");
        response.setCode("IST");

        when(airportService.createAirport(any(DtoAirportRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post(SYSTEM + AIRPORT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "airportName":"Istanbul Airport",
                                          "country":"Turkey",
                                          "city":"Istanbul",
                                          "code":"IST"
                                        }
                                        """)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.airportName").value("Istanbul Airport"))
                .andExpect(jsonPath("$.country").value("Turkey"))
                .andExpect(jsonPath("$.city").value("Istanbul"))
                .andExpect(jsonPath("$.code").value("IST"));

        verify(airportService)
                .createAirport(any(DtoAirportRequest.class));
    }

    @Test
    void getAllAirports_shouldReturnAirportList() throws Exception {

        DtoAirport firstAirport = new DtoAirport();
        firstAirport.setId(1L);
        firstAirport.setAirportName("Istanbul Airport");
        firstAirport.setCountry("Turkey");
        firstAirport.setCity("Istanbul");
        firstAirport.setCode("IST");

        DtoAirport secondAirport = new DtoAirport();
        secondAirport.setId(2L);
        secondAirport.setAirportName("Esenboga Airport");
        secondAirport.setCountry("Turkey");
        secondAirport.setCity("Ankara");
        secondAirport.setCode("ESB");

        when(airportService.getAllAirports())
                .thenReturn(List.of(firstAirport, secondAirport));

        mockMvc.perform(get(SYSTEM + AIRPORT_ALL))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].airportName").value("Istanbul Airport"))
                .andExpect(jsonPath("$[0].country").value("Turkey"))
                .andExpect(jsonPath("$[0].city").value("Istanbul"))
                .andExpect(jsonPath("$[0].code").value("IST"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].airportName").value("Esenboga Airport"))
                .andExpect(jsonPath("$[1].country").value("Turkey"))
                .andExpect(jsonPath("$[1].city").value("Ankara"))
                .andExpect(jsonPath("$[1].code").value("ESB"));

        verify(airportService).getAllAirports();
    }

    @Test
    void getAllAirports_shouldReturnEmptyList() throws Exception {

        when(airportService.getAllAirports())
                .thenReturn(List.of());

        mockMvc.perform(get(SYSTEM + AIRPORT_ALL))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(0));

        verify(airportService).getAllAirports();
    }

    @Test
    void createAirport_shouldReturnBadRequest_whenRequestIsInvalid() throws Exception {

        String invalidRequest = """
                {
                  "airportName":"",
                  "country":"",
                  "city":"",
                  "code":"12"
                }
                """;

        mockMvc.perform(
                        post(SYSTEM + AIRPORT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest)
                )
                .andExpect(status().isBadRequest());

        verify(airportService, never())
                .createAirport(any(DtoAirportRequest.class));
    }

    @Test
    void createAirport_shouldReturnBadRequest_whenRequestBodyIsMissing() throws Exception {

        mockMvc.perform(
                        post(SYSTEM + AIRPORT_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isBadRequest());

        verify(airportService, never())
                .createAirport(any(DtoAirportRequest.class));
    }

}