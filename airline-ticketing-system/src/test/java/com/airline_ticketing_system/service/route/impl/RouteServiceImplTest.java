package com.airline_ticketing_system.service.route.impl;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteRequest;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.entity.Route;
import com.airline_ticketing_system.exception.AirportException;
import com.airline_ticketing_system.exception.RouteException;
import com.airline_ticketing_system.repository.AirportRepository;
import com.airline_ticketing_system.repository.RouteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RouteServiceImplTest {

    @Mock
    private RouteRepository routeRepository;

    @Mock
    private AirportRepository airportRepository;

    @InjectMocks
    private RouteServiceImpl routeService;

    private DtoRouteRequest dtoRouteRequest;
    private Airport departureAirport;
    private Airport arrivalAirport;

    @BeforeEach
    void setUp() {

        dtoRouteRequest = new DtoRouteRequest();
        dtoRouteRequest.setDepartureAirport(1L);
        dtoRouteRequest.setArrivalAirport(2L);
        dtoRouteRequest.setDistanceKm(1200);

        departureAirport = new Airport();
        departureAirport.setId(1L);
        departureAirport.setAirportName("Istanbul Airport");
        departureAirport.setCountry("Türkiye");
        departureAirport.setCity("Istanbul");
        departureAirport.setCode("IST");

        arrivalAirport = new Airport();
        arrivalAirport.setId(2L);
        arrivalAirport.setAirportName("Esenboga Airport");
        arrivalAirport.setCountry("Türkiye");
        arrivalAirport.setCity("Ankara");
        arrivalAirport.setCode("ESB");
    }

    @Test
    void createRoute_shouldCreateRouteSuccessfully() {

        when(airportRepository.findById(1L))
                .thenReturn(Optional.of(departureAirport));

        when(airportRepository.findById(2L))
                .thenReturn(Optional.of(arrivalAirport));

        when(routeRepository.save(any(Route.class)))
                .thenAnswer(invocation -> {
                    Route route = invocation.getArgument(0);
                    route.setId(10L);
                    return route;
                });

        DtoRoute result = routeService.createRoute(dtoRouteRequest);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("Istanbul Airport", result.getDepartureAirportName());
        assertEquals("Esenboga Airport", result.getArrivalAirportName());
        assertEquals(1200, result.getDistanceKm());

        ArgumentCaptor<Route> routeCaptor =
                ArgumentCaptor.forClass(Route.class);

        verify(routeRepository).save(routeCaptor.capture());

        Route savedRoute = routeCaptor.getValue();

        assertEquals(departureAirport, savedRoute.getDepartureAirport());
        assertEquals(arrivalAirport, savedRoute.getArrivalAirport());
        assertEquals(1200, savedRoute.getDistanceKm());

        verify(airportRepository).findById(1L);
        verify(airportRepository).findById(2L);
        verify(routeRepository).save(any(Route.class));
    }

    @Test
    void createRoute_shouldThrowAirportException_whenDepartureAirportNotFound() {

        when(airportRepository.findById(1L))
                .thenReturn(Optional.empty());

        AirportException exception = assertThrows(
                AirportException.class,
                () -> routeService.createRoute(dtoRouteRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("1"));

        verify(airportRepository).findById(1L);

        verify(airportRepository, never()).findById(2L);
        verify(routeRepository, never()).save(any(Route.class));
    }

    @Test
    void createRoute_shouldThrowAirportException_whenArrivalAirportNotFound() {

        when(airportRepository.findById(1L))
                .thenReturn(Optional.of(departureAirport));

        when(airportRepository.findById(2L))
                .thenReturn(Optional.empty());

        AirportException exception = assertThrows(
                AirportException.class,
                () -> routeService.createRoute(dtoRouteRequest)
        );

        assertNotNull(exception);

        verify(airportRepository).findById(1L);
        verify(airportRepository).findById(2L);

        verify(routeRepository, never()).save(any(Route.class));
    }

    @Test
    void createRoute_shouldThrowRouteException_whenDepartureAndArrivalAreSame() {

        dtoRouteRequest.setDepartureAirport(1L);
        dtoRouteRequest.setArrivalAirport(1L);

        when(airportRepository.findById(1L))
                .thenReturn(Optional.of(departureAirport));

        RouteException exception = assertThrows(
                RouteException.class,
                () -> routeService.createRoute(dtoRouteRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("Istanbul Airport"));

        verify(airportRepository, times(2)).findById(1L);

        verify(routeRepository, never()).save(any(Route.class));
    }

    @Test
    void showAllRoutes_shouldReturnRouteListSuccessfully() {

        Route firstRoute = new Route();
        firstRoute.setId(10L);
        firstRoute.setDepartureAirport(departureAirport);
        firstRoute.setArrivalAirport(arrivalAirport);
        firstRoute.setDistanceKm(1200);

        Airport izmirAirport = new Airport();
        izmirAirport.setId(3L);
        izmirAirport.setAirportName("Adnan Menderes Airport");
        izmirAirport.setCountry("Türkiye");
        izmirAirport.setCity("Izmir");
        izmirAirport.setCode("ADB");

        Route secondRoute = new Route();
        secondRoute.setId(11L);
        secondRoute.setDepartureAirport(arrivalAirport);
        secondRoute.setArrivalAirport(izmirAirport);
        secondRoute.setDistanceKm(590);

        when(routeRepository.findAll())
                .thenReturn(List.of(firstRoute, secondRoute));

        List<DtoRoute> result = routeService.showAllRoutes();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(10L, result.get(0).getId());
        assertEquals(
                "Istanbul Airport",
                result.get(0).getDepartureAirportName()
        );
        assertEquals(
                "Esenboga Airport",
                result.get(0).getArrivalAirportName()
        );
        assertEquals(1200, result.get(0).getDistanceKm());

        assertEquals(11L, result.get(1).getId());
        assertEquals(
                "Esenboga Airport",
                result.get(1).getDepartureAirportName()
        );
        assertEquals(
                "Adnan Menderes Airport",
                result.get(1).getArrivalAirportName()
        );
        assertEquals(590, result.get(1).getDistanceKm());

        verify(routeRepository).findAll();
    }

    @Test
    void showAllRoutes_shouldThrowRouteException_whenRouteListIsEmpty() {

        when(routeRepository.findAll())
                .thenReturn(List.of());

        RouteException exception = assertThrows(
                RouteException.class,
                () -> routeService.showAllRoutes()
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage()
                        .contains("No routes found in the database.")
        );

        verify(routeRepository).findAll();
    }
}