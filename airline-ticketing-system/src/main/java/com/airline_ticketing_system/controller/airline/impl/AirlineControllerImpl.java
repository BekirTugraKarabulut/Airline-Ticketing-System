package com.airline_ticketing_system.controller.airline.impl;

import com.airline_ticketing_system.controller.airline.AirlineController;
import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;
import com.airline_ticketing_system.service.airline.AirlineService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import static com.airline_ticketing_system.config.RestApis.*;

import java.util.List;

@RestController
@RequestMapping(SYSTEM)
@Tag(name = "Airline Process", description = "Controller for managing airlines")
public class AirlineControllerImpl implements AirlineController {

    private final AirlineService airlineService;

    public AirlineControllerImpl(AirlineService airlineService) {
        this.airlineService = airlineService;
    }

    @PostMapping(AIRLINE_CREATE)
    @Override
    public DtoAirline createAirline(@Valid @RequestBody DtoAirlineRequest dtoAirlineRequest) {
        return airlineService.createAirline(dtoAirlineRequest);
    }

    @GetMapping(AIRLINE_ALL)
    @Override
    public List<DtoAirline> getAllAirlines() {
        return airlineService.getAllAirlines();
    }

}
