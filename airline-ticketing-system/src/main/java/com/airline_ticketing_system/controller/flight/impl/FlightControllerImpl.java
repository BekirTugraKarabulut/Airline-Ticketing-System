package com.airline_ticketing_system.controller.flight.impl;

import com.airline_ticketing_system.controller.flight.FlightController;
import com.airline_ticketing_system.dto.DtoFlight;
import com.airline_ticketing_system.dto.DtoFlightRequest;
import com.airline_ticketing_system.service.flight.FlightService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.airline_ticketing_system.config.RestApis.*;

@RestController
@RequestMapping(SYSTEM)
@Tag(name = "Flight Process", description = "Controller for managing flights")
public class FlightControllerImpl implements FlightController {

    private final FlightService flightService;

    public FlightControllerImpl(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping(FLIGHT_CREATE)
    @Override
    public DtoFlight createFlight(@Valid @RequestBody DtoFlightRequest dtoFlightRequest) {
        return flightService.createFlight(dtoFlightRequest);
    }

    @GetMapping(FLIGHT_ALL)
    @Override
    public List<DtoFlight> getAllFlights() {
        return flightService.getAllFlights();
    }

}
