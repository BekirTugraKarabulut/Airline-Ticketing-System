package com.airline_ticketing_system.service.ticket.flightByDb;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FlightByDbService {

    private final FlightRepository flightRepository;

    public FlightByDbService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight findTicketByFlightId(Long id) {

        Optional<Flight> flightOptional = flightRepository.findById(id);

        if (flightOptional.isPresent()) {
            return flightOptional.get();
        } else {
            throw new RuntimeException("Flight not found with id: " + id);
        }

    }

}
