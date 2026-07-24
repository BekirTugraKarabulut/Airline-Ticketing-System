package com.airline_ticketing_system.service.flight.impl;

import com.airline_ticketing_system.dto.DtoFlight;
import com.airline_ticketing_system.dto.DtoFlightRequest;
import com.airline_ticketing_system.entity.Airline;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Route;
import com.airline_ticketing_system.exception.AirlineException;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.exception.RouteException;
import com.airline_ticketing_system.repository.AirlineRepository;
import com.airline_ticketing_system.repository.FlightRepository;
import com.airline_ticketing_system.repository.RouteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FlightServiceImplTest {

    @Mock
    private FlightRepository flightRepository;

    @Mock
    private AirlineRepository airlineRepository;

    @Mock
    private RouteRepository routeRepository;

    @InjectMocks
    private FlightServiceImpl flightService;

    private DtoFlightRequest dtoFlightRequest;
    private Airline airline;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Route route;
    private Flight flight;

    @BeforeEach
    void setUp() {

        airline = new Airline();
        airline.setId(1L);
        airline.setName("Turkish Airlines");
        airline.setCode("THY");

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

        route = new Route();
        route.setId(1L);
        route.setDepartureAirport(departureAirport);
        route.setArrivalAirport(arrivalAirport);
        route.setDistanceKm(450);

        dtoFlightRequest = new DtoFlightRequest();
        dtoFlightRequest.setAirlineId(1L);
        dtoFlightRequest.setRouteId(1L);
        dtoFlightRequest.setDepartureTime(
                LocalDateTime.of(2026, 8, 10, 10, 0)
        );
        dtoFlightRequest.setArrivalTime(
                LocalDateTime.of(2026, 8, 10, 11, 30)
        );
        dtoFlightRequest.setCapacity(100);
        dtoFlightRequest.setBasePrice(new BigDecimal("1500.00"));

        flight = new Flight();
        flight.setId(10L);
        flight.setAirline(airline);
        flight.setRoute(route);
        flight.setDepartureTime(dtoFlightRequest.getDepartureTime());
        flight.setArrivalTime(dtoFlightRequest.getArrivalTime());
        flight.setCapacity(100);
        flight.setBasePrice(new BigDecimal("1500.00"));
        flight.setSoldSeats(0);
    }

    @Test
    void createFlight_shouldCreateFlightSuccessfully() {

        when(airlineRepository.findById(1L))
                .thenReturn(Optional.of(airline));

        when(routeRepository.findById(1L))
                .thenReturn(Optional.of(route));

        when(flightRepository.save(any(Flight.class)))
                .thenReturn(flight);

        DtoFlight result = flightService.createFlight(dtoFlightRequest);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("Turkish Airlines", result.getAirlineName());
        assertEquals(
                "Istanbul Airport",
                result.getDepartureAirportName()
        );
        assertEquals(
                "Esenboga Airport",
                result.getArrivalAirportName()
        );
        assertEquals(
                dtoFlightRequest.getDepartureTime(),
                result.getDepartureTime()
        );
        assertEquals(
                dtoFlightRequest.getArrivalTime(),
                result.getArrivalTime()
        );
        assertEquals(100, result.getCapacity());
        assertEquals(
                0,
                new BigDecimal("1500.00")
                        .compareTo(result.getBasePrice())
        );
        assertEquals(0, result.getSoldSeats());

        ArgumentCaptor<Flight> flightCaptor =
                ArgumentCaptor.forClass(Flight.class);

        verify(flightRepository).save(flightCaptor.capture());

        Flight savedFlight = flightCaptor.getValue();

        assertEquals(airline, savedFlight.getAirline());
        assertEquals(route, savedFlight.getRoute());
        assertEquals(100, savedFlight.getCapacity());
        assertEquals(0, savedFlight.getSoldSeats());

        assertEquals(
                0,
                new BigDecimal("1500.00")
                        .compareTo(savedFlight.getBasePrice())
        );

        verify(airlineRepository).findById(1L);
        verify(routeRepository).findById(1L);
        verify(flightRepository).save(any(Flight.class));
    }

    @Test
    void createFlight_shouldThrowAirlineException_whenAirlineNotFound() {

        when(airlineRepository.findById(1L))
                .thenReturn(Optional.empty());

        AirlineException exception = assertThrows(
                AirlineException.class,
                () -> flightService.createFlight(dtoFlightRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("1"));

        verify(airlineRepository).findById(1L);
        verify(routeRepository, never()).findById(anyLong());
        verify(flightRepository, never()).save(any(Flight.class));
    }

    @Test
    void createFlight_shouldThrowRouteException_whenRouteNotFound() {

        when(airlineRepository.findById(1L))
                .thenReturn(Optional.of(airline));

        when(routeRepository.findById(1L))
                .thenReturn(Optional.empty());

        RouteException exception = assertThrows(
                RouteException.class,
                () -> flightService.createFlight(dtoFlightRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("1"));

        verify(airlineRepository).findById(1L);
        verify(routeRepository).findById(1L);
        verify(flightRepository, never()).save(any(Flight.class));
    }

    @Test
    void createFlight_shouldThrowFlightException_whenTimesAreEqual() {

        LocalDateTime sameTime =
                LocalDateTime.of(2026, 8, 10, 10, 0);

        dtoFlightRequest.setDepartureTime(sameTime);
        dtoFlightRequest.setArrivalTime(sameTime);

        when(airlineRepository.findById(1L))
                .thenReturn(Optional.of(airline));

        when(routeRepository.findById(1L))
                .thenReturn(Optional.of(route));

        FlightException exception = assertThrows(
                FlightException.class,
                () -> flightService.createFlight(dtoFlightRequest)
        );

        assertNotNull(exception);

        verify(airlineRepository).findById(1L);
        verify(routeRepository).findById(1L);
        verify(flightRepository, never()).save(any(Flight.class));
    }

    @Test
    void createFlight_shouldThrowFlightException_whenDepartureIsAfterArrival() {

        dtoFlightRequest.setDepartureTime(
                LocalDateTime.of(2026, 8, 10, 14, 0)
        );

        dtoFlightRequest.setArrivalTime(
                LocalDateTime.of(2026, 8, 10, 12, 0)
        );

        when(airlineRepository.findById(1L))
                .thenReturn(Optional.of(airline));

        when(routeRepository.findById(1L))
                .thenReturn(Optional.of(route));

        FlightException exception = assertThrows(
                FlightException.class,
                () -> flightService.createFlight(dtoFlightRequest)
        );

        assertNotNull(exception);

        verify(airlineRepository).findById(1L);
        verify(routeRepository).findById(1L);
        verify(flightRepository, never()).save(any(Flight.class));
    }

    @Test
    void getAllFlights_shouldReturnFlightListSuccessfully() {

        Flight secondFlight = new Flight();
        secondFlight.setId(11L);
        secondFlight.setAirline(airline);
        secondFlight.setRoute(route);
        secondFlight.setDepartureTime(
                LocalDateTime.of(2026, 8, 11, 15, 0)
        );
        secondFlight.setArrivalTime(
                LocalDateTime.of(2026, 8, 11, 16, 30)
        );
        secondFlight.setCapacity(150);
        secondFlight.setBasePrice(new BigDecimal("2000.00"));
        secondFlight.setSoldSeats(15);

        when(flightRepository.findAll())
                .thenReturn(List.of(flight, secondFlight));

        List<DtoFlight> result = flightService.getAllFlights();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(10L, result.get(0).getId());
        assertEquals(
                "Turkish Airlines",
                result.get(0).getAirlineName()
        );
        assertEquals(
                "Istanbul Airport",
                result.get(0).getDepartureAirportName()
        );
        assertEquals(
                "Esenboga Airport",
                result.get(0).getArrivalAirportName()
        );
        assertEquals(100, result.get(0).getCapacity());
        assertEquals(0, result.get(0).getSoldSeats());

        assertEquals(11L, result.get(1).getId());
        assertEquals(150, result.get(1).getCapacity());
        assertEquals(15, result.get(1).getSoldSeats());

        assertEquals(
                0,
                new BigDecimal("2000.00")
                        .compareTo(result.get(1).getBasePrice())
        );

        verify(flightRepository).findAll();
    }

    @Test
    void getAllFlights_shouldThrowFlightException_whenFlightListIsEmpty() {

        when(flightRepository.findAll())
                .thenReturn(List.of());

        FlightException exception = assertThrows(
                FlightException.class,
                () -> flightService.getAllFlights()
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage().contains("Flight not found.")
        );

        verify(flightRepository).findAll();
    }
}