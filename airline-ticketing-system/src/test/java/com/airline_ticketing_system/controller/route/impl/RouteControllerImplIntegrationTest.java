package com.airline_ticketing_system.controller.route.impl;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteRequest;
import com.airline_ticketing_system.service.route.RouteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static com.airline_ticketing_system.config.RestApis.ROUTE_ALL;
import static com.airline_ticketing_system.config.RestApis.ROUTE_CREATE;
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

@WebMvcTest(RouteControllerImpl.class)
@ContextConfiguration(classes = RouteControllerImpl.class)
class RouteControllerImplIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RouteService routeService;

    @Test
    void createRoute_shouldReturnCreatedRoute() throws Exception {

        DtoRoute response = new DtoRoute();
        response.setId(1L);
        response.setDepartureAirportName("Istanbul Airport");
        response.setArrivalAirportName("Esenboga Airport");
        response.setDistanceKm(450);

        when(routeService.createRoute(any(DtoRouteRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post(SYSTEM + ROUTE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "departureAirport": 1,
                                          "arrivalAirport": 2,
                                          "distanceKm": 450
                                        }
                                        """)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.departureAirportName")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$.arrivalAirportName")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$.distanceKm").value(450));

        verify(routeService)
                .createRoute(any(DtoRouteRequest.class));
    }

    @Test
    void showAllRoutes_shouldReturnRouteList() throws Exception {

        DtoRoute firstRoute = new DtoRoute();
        firstRoute.setId(1L);
        firstRoute.setDepartureAirportName("Istanbul Airport");
        firstRoute.setArrivalAirportName("Esenboga Airport");
        firstRoute.setDistanceKm(450);

        DtoRoute secondRoute = new DtoRoute();
        secondRoute.setId(2L);
        secondRoute.setDepartureAirportName("Esenboga Airport");
        secondRoute.setArrivalAirportName("Adnan Menderes Airport");
        secondRoute.setDistanceKm(590);

        when(routeService.showAllRoutes())
                .thenReturn(List.of(firstRoute, secondRoute));

        mockMvc.perform(
                        get(SYSTEM + ROUTE_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].departureAirportName")
                        .value("Istanbul Airport"))
                .andExpect(jsonPath("$[0].arrivalAirportName")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$[0].distanceKm").value(450))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].departureAirportName")
                        .value("Esenboga Airport"))
                .andExpect(jsonPath("$[1].arrivalAirportName")
                        .value("Adnan Menderes Airport"))
                .andExpect(jsonPath("$[1].distanceKm").value(590));

        verify(routeService).showAllRoutes();
    }

    @Test
    void showAllRoutes_shouldReturnEmptyList() throws Exception {

        when(routeService.showAllRoutes())
                .thenReturn(List.of());

        mockMvc.perform(
                        get(SYSTEM + ROUTE_ALL)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.length()").value(0));

        verify(routeService).showAllRoutes();
    }

    @Test
    void createRoute_shouldReturnBadRequest_whenRequestIsInvalid()
            throws Exception {

        String invalidRequest = """
                {
                  "departureAirport": null,
                  "arrivalAirport": null,
                  "distanceKm": null
                }
                """;

        mockMvc.perform(
                        post(SYSTEM + ROUTE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest)
                )
                .andExpect(status().isBadRequest());

        verify(routeService, never())
                .createRoute(any(DtoRouteRequest.class));
    }

    @Test
    void createRoute_shouldReturnBadRequest_whenRequestBodyIsMissing()
            throws Exception {

        mockMvc.perform(
                        post(SYSTEM + ROUTE_CREATE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isBadRequest());

        verify(routeService, never())
                .createRoute(any(DtoRouteRequest.class));
    }
}

