package com.airline_ticketing_system.service.airports.impl;

import com.airline_ticketing_system.dto.DtoAirport;
import com.airline_ticketing_system.dto.DtoAirportRequest;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.exception.AirportException;
import com.airline_ticketing_system.repository.AirportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AirportServiceImplTest {

    @Mock
    private AirportRepository airportRepository;

    @InjectMocks
    private AirportServiceImpl airportService;

    private DtoAirportRequest dtoAirportRequest;
    private Airport airport;

    @BeforeEach
    void setUp() {

        dtoAirportRequest = new DtoAirportRequest();
        dtoAirportRequest.setAirportName("Istanbul Airport");
        dtoAirportRequest.setCountry("Türkiye");
        dtoAirportRequest.setCity("Istanbul");
        dtoAirportRequest.setCode("IST");

        airport = new Airport();
        airport.setId(1L);
        airport.setAirportName("Istanbul Airport");
        airport.setCountry("Türkiye");
        airport.setCity("Istanbul");
        airport.setCode("IST");
    }

    @Test
    void createAirport_shouldCreateAirportSuccessfully() {

        when(airportRepository.findByAirportName("Istanbul Airport"))
                .thenReturn(Optional.empty());

        when(airportRepository.save(any(Airport.class)))
                .thenReturn(airport);

        DtoAirport result =
                airportService.createAirport(dtoAirportRequest);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Istanbul Airport", result.getAirportName());
        assertEquals("Türkiye", result.getCountry());
        assertEquals("Istanbul", result.getCity());
        assertEquals("IST", result.getCode());

        verify(airportRepository, times(1))
                .findByAirportName("Istanbul Airport");

        verify(airportRepository, times(1))
                .save(any(Airport.class));
    }

    @Test
    void createAirport_shouldThrowAirportException_whenAirportAlreadyExists() {

        when(airportRepository.findByAirportName("Istanbul Airport"))
                .thenReturn(Optional.of(airport));

        AirportException exception = assertThrows(
                AirportException.class,
                () -> airportService.createAirport(dtoAirportRequest)
        );

        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("Istanbul Airport"));

        verify(airportRepository, times(1))
                .findByAirportName("Istanbul Airport");

        verify(airportRepository, never())
                .save(any(Airport.class));
    }

    @Test
    void getAllAirports_shouldReturnAirportListSuccessfully() {

        Airport secondAirport = new Airport();
        secondAirport.setId(2L);
        secondAirport.setAirportName("Sabiha Gokcen Airport");
        secondAirport.setCountry("Türkiye");
        secondAirport.setCity("Istanbul");
        secondAirport.setCode("SAW");

        when(airportRepository.findAll())
                .thenReturn(List.of(airport, secondAirport));

        List<DtoAirport> result =
                airportService.getAllAirports();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(1L, result.get(0).getId());
        assertEquals("Istanbul Airport", result.get(0).getAirportName());
        assertEquals("Türkiye", result.get(0).getCountry());
        assertEquals("Istanbul", result.get(0).getCity());
        assertEquals("IST", result.get(0).getCode());

        assertEquals(2L, result.get(1).getId());
        assertEquals("Sabiha Gokcen Airport", result.get(1).getAirportName());
        assertEquals("Türkiye", result.get(1).getCountry());
        assertEquals("Istanbul", result.get(1).getCity());
        assertEquals("SAW", result.get(1).getCode());

        verify(airportRepository, times(1)).findAll();
    }

    @Test
    void getAllAirports_shouldThrowAirportException_whenAirportListIsEmpty() {

        when(airportRepository.findAll())
                .thenReturn(List.of());

        AirportException exception = assertThrows(
                AirportException.class,
                () -> airportService.getAllAirports()
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage()
                        .contains("No airports found in the database.")
        );

        verify(airportRepository, times(1)).findAll();
    }
}