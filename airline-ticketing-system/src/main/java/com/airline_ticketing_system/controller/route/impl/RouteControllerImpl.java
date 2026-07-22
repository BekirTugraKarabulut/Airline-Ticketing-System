package com.airline_ticketing_system.controller.route.impl;

import com.airline_ticketing_system.controller.route.RouteController;
import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteRequest;
import com.airline_ticketing_system.service.route.RouteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.airline_ticketing_system.config.RestApis.*;

@RestController
@RequestMapping(SYSTEM)
@Tag(name = "Route Process", description = "Controller for managing routes")
public class RouteControllerImpl implements RouteController {

    private final RouteService routeService;

    public RouteControllerImpl(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping(ROUTE_CREATE)
    @Override
    public DtoRoute createRoute(@Valid @RequestBody DtoRouteRequest dtoRouteRequest) {
        return routeService.createRoute(dtoRouteRequest);
    }

    @GetMapping(ROUTE_ALL)
    @Override
    public List<DtoRoute> showAllRoutes() {
        return routeService.showAllRoutes();
    }

}
