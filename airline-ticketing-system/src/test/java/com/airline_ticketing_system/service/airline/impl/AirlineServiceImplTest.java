package com.airline_ticketing_system.service.airline.impl;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;
import com.airline_ticketing_system.entity.Airline;
import com.airline_ticketing_system.exception.AirlineException;
import com.airline_ticketing_system.repository.AirlineRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AirlineServiceImplTest {

    @Mock
    private AirlineRepository airlineRepository;

    @InjectMocks
    private AirlineServiceImpl airlineService;

    private DtoAirlineRequest dtoAirlineRequest;
    private Airline airline;

    @BeforeEach
    void setUp() {

        dtoAirlineRequest = new DtoAirlineRequest();
        dtoAirlineRequest.setName("Turkish Airlines");
        dtoAirlineRequest.setCode("THY");

        airline = new Airline();
        airline.setId(1L);
        airline.setName("Turkish Airlines");
        airline.setCode("THY");
    }

    @Test
    void createAirline_shouldCreateAirlineSuccessfully() {

        when(airlineRepository.findByName("Turkish Airlines"))
                .thenReturn(Optional.empty());

        when(airlineRepository.save(any(Airline.class)))
                .thenReturn(airline);

        DtoAirline result =
                airlineService.createAirline(dtoAirlineRequest);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Turkish Airlines", result.getName());
        assertEquals("THY", result.getCode());

        verify(airlineRepository, times(1))
                .findByName("Turkish Airlines");

        verify(airlineRepository, times(1))
                .save(any(Airline.class));
    }

    @Test
    void createAirline_shouldThrowAirlineException_whenAirlineAlreadyExists() {

        when(airlineRepository.findByName("Turkish Airlines"))
                .thenReturn(Optional.of(airline));

        AirlineException exception = assertThrows(
                AirlineException.class,
                () -> airlineService.createAirline(dtoAirlineRequest)
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage().contains("Turkish Airlines")
        );

        verify(airlineRepository, times(1))
                .findByName("Turkish Airlines");

        verify(airlineRepository, never())
                .save(any(Airline.class));
    }

    @Test
    void getAllAirlines_shouldReturnAirlineListSuccessfully() {

        Airline secondAirline = new Airline();
        secondAirline.setId(2L);
        secondAirline.setName("Pegasus Airlines");
        secondAirline.setCode("PGS");

        when(airlineRepository.findAll())
                .thenReturn(List.of(airline, secondAirline));

        List<DtoAirline> result =
                airlineService.getAllAirlines();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(1L, result.get(0).getId());
        assertEquals("Turkish Airlines", result.get(0).getName());
        assertEquals("THY", result.get(0).getCode());

        assertEquals(2L, result.get(1).getId());
        assertEquals("Pegasus Airlines", result.get(1).getName());
        assertEquals("PGS", result.get(1).getCode());

        verify(airlineRepository, times(1)).findAll();
    }

    @Test
    void getAllAirlines_shouldThrowAirlineException_whenAirlineListIsEmpty() {

        when(airlineRepository.findAll())
                .thenReturn(List.of());

        AirlineException exception = assertThrows(
                AirlineException.class,
                () -> airlineService.getAllAirlines()
        );

        assertNotNull(exception);
        assertTrue(
                exception.getMessage()
                        .contains("No airlines found in the database.")
        );

        verify(airlineRepository, times(1)).findAll();
    }
}