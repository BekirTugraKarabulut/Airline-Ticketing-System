package com.airline_ticketing_system.controller.airports.impl;

import com.airline_ticketing_system.controller.airports.AirportController;
import com.airline_ticketing_system.dto.DtoAirport;
import com.airline_ticketing_system.dto.DtoAirportRequest;
import com.airline_ticketing_system.service.airports.AirportService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static com.airline_ticketing_system.config.RestApis.*;

@RestController
@RequestMapping(SYSTEM)
@Tag(name = "Airport Process", description = "Controller for managing airports")
public class AirportControllerImpl implements AirportController {

    private final AirportService airportService;

    public AirportControllerImpl(AirportService airportService) {
        this.airportService = airportService;
    }

    @PostMapping(AIRPORT_CREATE)
    @Override
    public DtoAirport createAirport(@Valid @RequestBody DtoAirportRequest dtoAirportRequest) {
        return airportService.createAirport(dtoAirportRequest);
    }

    @GetMapping(AIRPORT_ALL)
    @Override
    public List<DtoAirport> getAllAirports() {
        return airportService.getAllAirports();
    }

}
