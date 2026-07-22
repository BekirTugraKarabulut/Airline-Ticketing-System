package com.airline_ticketing_system.service.flight.impl;

import com.airline_ticketing_system.dto.DtoFlight;
import com.airline_ticketing_system.dto.DtoFlightRequest;
import com.airline_ticketing_system.entity.Airline;
import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.entity.Route;
import com.airline_ticketing_system.repository.AirlineRepository;
import com.airline_ticketing_system.repository.FlightRepository;
import com.airline_ticketing_system.repository.RouteRepository;
import com.airline_ticketing_system.service.flight.FlightService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;
    private final AirlineRepository airlineRepository;
    private final RouteRepository routeRepository;

    public FlightServiceImpl(FlightRepository flightRepository, AirlineRepository airlineRepository, RouteRepository routeRepository) {
        this.flightRepository = flightRepository;
        this.airlineRepository = airlineRepository;
        this.routeRepository = routeRepository;
    }


    @Override
    public DtoFlight createFlight(DtoFlightRequest dtoFlightRequest) {

        Flight flight = new Flight();

        Airline airline = airlineRepository.findById(dtoFlightRequest.getAirlineId())
                .orElseThrow(() -> new IllegalArgumentException("Airline not found with id: " + dtoFlightRequest.getAirlineId()));
        flight.setAirline(airline);

        Route route = routeRepository.findById(dtoFlightRequest.getRouteId())
                .orElseThrow( () -> new IllegalArgumentException("Route not found with id: " + dtoFlightRequest.getRouteId()));
        flight.setRoute(route);

        flight.setDepartureTime(dtoFlightRequest.getDepartureTime());
        flight.setArrivalTime(dtoFlightRequest.getArrivalTime());

        if(!flight.getDepartureTime().isBefore(flight.getArrivalTime())){
            throw new IllegalArgumentException("Departure time must be before arrival time");
        }

        flight.setCapacity(dtoFlightRequest.getCapacity());
        flight.setBasePrice(dtoFlightRequest.getBasePrice());
        flight.setSoldSeats(0);
        Flight dbFlight = flightRepository.save(flight);

        return DtoFlight.builder()
                .id(dbFlight.getId())
                .airlineName(dbFlight.getAirline().getName())
                .departureAirportName(dbFlight.getRoute().getDepartureAirport().getAirportName())
                .arrivalAirportName(dbFlight.getRoute().getArrivalAirport().getAirportName())
                .departureTime(dbFlight.getDepartureTime())
                .arrivalTime(dbFlight.getArrivalTime())
                .capacity(dbFlight.getCapacity())
                .basePrice(dbFlight.getBasePrice())
                .soldSeats(dbFlight.getSoldSeats())
                .build();
    }

    @Override
    public List<DtoFlight> getAllFlights() {

        List<Flight> flights = flightRepository.findAll();

        if(flights.isEmpty()){
            throw new RuntimeException("No flights found");
        }
        else{
            return flights.stream().map(flight -> {
                DtoFlight dtoFlight = new DtoFlight();
                dtoFlight.setId(flight.getId());
                dtoFlight.setAirlineName(flight.getAirline().getName());
                dtoFlight.setDepartureAirportName(flight.getRoute().getDepartureAirport().getAirportName());
                dtoFlight.setArrivalAirportName(flight.getRoute().getArrivalAirport().getAirportName());
                dtoFlight.setDepartureTime(flight.getDepartureTime());
                dtoFlight.setArrivalTime(flight.getArrivalTime());
                dtoFlight.setCapacity(flight.getCapacity());
                dtoFlight.setBasePrice(flight.getBasePrice());
                dtoFlight.setSoldSeats(flight.getSoldSeats());
                return dtoFlight;
            }).toList();

        }
    }
}
