package com.airline_ticketing_system.service.route.impl;

import com.airline_ticketing_system.dto.DtoRoute;
import com.airline_ticketing_system.dto.DtoRouteUI;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.entity.Route;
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
    public DtoRoute createRoute(DtoRouteUI dtoRouteUI) {

        Route route = new Route();

        Airport departureAirport = airportRepository.findById(dtoRouteUI.getDepartureAirport())
                .orElseThrow(() -> new IllegalArgumentException("Departure airport not found with ID: " + dtoRouteUI.getDepartureAirport()));
        route.setDepartureAirport(departureAirport);

        Airport arrivalAirport = airportRepository.findById(dtoRouteUI.getArrivalAirport())
                .orElseThrow(() -> new IllegalArgumentException("Arrival airport not found with ID: " + dtoRouteUI.getArrivalAirport()));
        route.setArrivalAirport(arrivalAirport);

        if(route.getDepartureAirport().getId().equals(route.getDepartureAirport().getId())) {
            throw new IllegalArgumentException("Departure and arrival airports cannot be the same.");
        }

        route.setDistanceKm(dtoRouteUI.getDistanceKm());
        routeRepository.save(route);

        DtoRoute dtoRoute = new DtoRoute();
        dtoRoute.setDepartureAirportName(departureAirport.getAirportName());
        dtoRoute.setArrivalAirportName(arrivalAirport.getAirportName());
        dtoRoute.setDistanceKm(route.getDistanceKm());

        return dtoRoute;
    }

    @Override
    public List<DtoRoute> showAllRoutes() {

        List<Route> routes = routeRepository.findAll();

        if (routes.isEmpty()) {
            throw new IllegalArgumentException("No routes found.");
        } else {
            return routes.stream().map(route -> {
                DtoRoute dtoRoute = new DtoRoute();
                dtoRoute.setDepartureAirportName(route.getDepartureAirport().getAirportName());
                dtoRoute.setArrivalAirportName(route.getArrivalAirport().getAirportName());
                dtoRoute.setDistanceKm(route.getDistanceKm());
                return dtoRoute;
            }).toList();

        }
    }
}
