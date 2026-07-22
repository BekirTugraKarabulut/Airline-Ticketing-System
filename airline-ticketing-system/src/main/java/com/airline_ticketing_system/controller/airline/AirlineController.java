package com.airline_ticketing_system.controller.airline;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;

import java.util.List;

public interface AirlineController {

    DtoAirline createAirline(DtoAirlineRequest dtoAirlineRequest);

    List<DtoAirline> getAllAirlines();

}
