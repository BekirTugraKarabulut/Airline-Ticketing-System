package com.airline_ticketing_system.service.ticket.flightByDb;

import com.airline_ticketing_system.entity.Flight;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.FlightException;
import com.airline_ticketing_system.exception.MessageType;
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
            throw new FlightException(new ErrorMessage(MessageType.FLIGHT_NOT_FOUND , id.toString()));
        }

    }

}
