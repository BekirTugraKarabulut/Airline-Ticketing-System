package com.airline_ticketing_system.service.airline;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;

import java.util.List;

public interface AirlineService {

    DtoAirline createAirline(DtoAirlineRequest dtoAirlineRequest);

    List<DtoAirline> getAllAirlines();

}
