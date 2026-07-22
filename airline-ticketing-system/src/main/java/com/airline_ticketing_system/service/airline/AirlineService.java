package com.airline_ticketing_system.service.airline;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineUI;

import java.util.List;

public interface AirlineService {

    DtoAirline createAirline(DtoAirlineUI dtoAirlineUI);

    List<DtoAirline> getAllAirlines();

}
