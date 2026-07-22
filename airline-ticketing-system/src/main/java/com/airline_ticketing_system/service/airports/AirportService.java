package com.airline_ticketing_system.service.airports;

import com.airline_ticketing_system.dto.DtoAirport;
import com.airline_ticketing_system.dto.DtoAirportUI;

import java.util.List;

public interface AirportService {

    DtoAirport createAirport(DtoAirportUI dtoAirportUI);

    List<DtoAirport> getAllAirports();

}
