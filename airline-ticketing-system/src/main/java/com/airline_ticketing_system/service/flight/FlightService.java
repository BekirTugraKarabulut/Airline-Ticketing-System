package com.airline_ticketing_system.service.flight;

import com.airline_ticketing_system.dto.DtoFlight;
import com.airline_ticketing_system.dto.DtoFlightRequest;

import java.util.List;

public interface FlightService {

    DtoFlight createFlight(DtoFlightRequest dtoFlightRequest);

    List<DtoFlight> getAllFlights();

}
