package com.airline_ticketing_system.controller.airline.impl;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;
import com.airline_ticketing_system.service.airline.AirlineService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static com.airline_ticketing_system.config.RestApis.AIRLINE_ALL;
import static com.airline_ticketing_system.config.RestApis.AIRLINE_CREATE;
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

@WebMvcTest(AirlineControllerImpl.class)
@ContextConfiguration(classes = AirlineControllerImpl.class)
class AirlineControllerImplIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AirlineService airlineService;

    @Test
    void createAirline_shouldReturnCreatedAirline() throws Exception {

        DtoAirline response = new DtoAirline();
        response.setId(1L);
        response.setName("Turkish Airlines");
        response.setCode("THY");

        when(airlineService.createAirline(any(DtoAirlineRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post(SYSTEM + AIRLINE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "name": "Turkish Airlines",
                                          "code": "THY"
                                        }
                                        """)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$.code").value("THY"));

        verify(airlineService)
                .createAirline(any(DtoAirlineRequest.class));
    }

    @Test
    void getAllAirlines_shouldReturnAirlineList() throws Exception {

        DtoAirline firstAirline = new DtoAirline();
        firstAirline.setId(1L);
        firstAirline.setName("Turkish Airlines");
        firstAirline.setCode("THY");

        DtoAirline secondAirline = new DtoAirline();
        secondAirline.setId(2L);
        secondAirline.setName("Pegasus Airlines");
        secondAirline.setCode("PGT");

        when(airlineService.getAllAirlines())
                .thenReturn(List.of(firstAirline, secondAirline));

        mockMvc.perform(
                        get(SYSTEM + AIRLINE_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Turkish Airlines"))
                .andExpect(jsonPath("$[0].code").value("THY"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name")
                        .value("Pegasus Airlines"))
                .andExpect(jsonPath("$[1].code").value("PGT"));

        verify(airlineService).getAllAirlines();
    }

    @Test
    void getAllAirlines_shouldReturnEmptyList() throws Exception {

        when(airlineService.getAllAirlines())
                .thenReturn(List.of());

        mockMvc.perform(
                        get(SYSTEM + AIRLINE_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(0));

        verify(airlineService).getAllAirlines();
    }

    @Test
    void createAirline_shouldReturnBadRequest_whenRequestIsInvalid()
            throws Exception {

        String invalidRequest = """
                {
                  "name": "",
                  "code": ""
                }
                """;

        mockMvc.perform(
                        post(SYSTEM + AIRLINE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest)
                )
                .andExpect(status().isBadRequest());

        verify(airlineService, never())
                .createAirline(any(DtoAirlineRequest.class));
    }

    @Test
    void createAirline_shouldReturnBadRequest_whenRequestBodyIsMissing()
            throws Exception {

        mockMvc.perform(
                        post(SYSTEM + AIRLINE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isBadRequest());

        verify(airlineService, never())
                .createAirline(any(DtoAirlineRequest.class));
    }
}