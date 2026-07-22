package com.airline_ticketing_system.service.route;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteUI;

import java.util.List;

public interface RouteService {

    DtoRoute createRoute(DtoRouteUI dtoRouteUI);

    List<DtoRoute> showAllRoutes();

}
