package com.airline_ticketing_system.controller.route;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteUI;

import java.util.List;

public interface RouteController {

    DtoRoute createRoute(DtoRouteUI dtoRouteUI);

    List<DtoRoute> showAllRoutes();

}
