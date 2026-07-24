package com.airline_ticketing_system.service.route.impl;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteRequest;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.entity.Route;
import com.airline_ticketing_system.exception.AirportException;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.exception.RouteException;
import com.airline_ticketing_system.repository.AirportRepository;
import com.airline_ticketing_system.repository.RouteRepository;
import com.airline_ticketing_system.service.route.RouteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final AirportRepository airportRepository;

    public RouteServiceImpl(RouteRepository routeRepository, AirportRepository airportRepository) {
        this.routeRepository = routeRepository;
        this.airportRepository = airportRepository;
    }

    @Override
    public DtoRoute createRoute(DtoRouteRequest dtoRouteRequest) {

        Route route = new Route();

        Airport departureAirport = airportRepository.findById(dtoRouteRequest.getDepartureAirport())
                .orElseThrow(() -> new AirportException(new ErrorMessage(MessageType.AIRPORT_NOT_FOUND , dtoRouteRequest.getDepartureAirport().toString())));
        route.setDepartureAirport(departureAirport);

        Airport arrivalAirport = airportRepository.findById(dtoRouteRequest.getArrivalAirport())
                .orElseThrow(() -> new AirportException(new ErrorMessage(MessageType.AIRPORT_NOT_FOUND , dtoRouteRequest.getDepartureAirport().toString())));
        route.setArrivalAirport(arrivalAirport);

        if(route.getDepartureAirport().getId().equals(route.getArrivalAirport().getId())) {
            throw new RouteException(new ErrorMessage(MessageType.AIRPORT_DEPERTURE_ARRIVAL_SAME ,
                    "Departure Airport = "+ route.getDepartureAirport().getAirportName()+
                    " - Arrival Airport = "+ route.getArrivalAirport().getAirportName()));
        }

        route.setDistanceKm(dtoRouteRequest.getDistanceKm());
        routeRepository.save(route);

        DtoRoute dtoRoute = new DtoRoute();
        dtoRoute.setId(route.getId());
        dtoRoute.setDepartureAirportName(departureAirport.getAirportName());
        dtoRoute.setArrivalAirportName(arrivalAirport.getAirportName());
        dtoRoute.setDistanceKm(route.getDistanceKm());

        return dtoRoute;
    }

    @Override
    public List<DtoRoute> showAllRoutes() {

        List<Route> routes = routeRepository.findAll();

        if (routes.isEmpty()) {
            throw new RouteException(new ErrorMessage(MessageType.ROUTES_LIST_EMPTY , "No routes found in the database."));
        } else {
            return routes.stream().map(route -> {
                DtoRoute dtoRoute = new DtoRoute();
                dtoRoute.setId(route.getId());
                dtoRoute.setDepartureAirportName(route.getDepartureAirport().getAirportName());
                dtoRoute.setArrivalAirportName(route.getArrivalAirport().getAirportName());
                dtoRoute.setDistanceKm(route.getDistanceKm());
                return dtoRoute;
            }).toList();

        }
    }
}
