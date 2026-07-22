package com.airline_ticketing_system.service.route;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteRequest;

import java.util.List;

public interface RouteService {

    DtoRoute createRoute(DtoRouteRequest dtoRouteRequest);

    List<DtoRoute> showAllRoutes();

}
