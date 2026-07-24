package com.airline_ticketing_system.service.airports.impl;

import com.airline_ticketing_system.dto.DtoAirport;
import com.airline_ticketing_system.dto.DtoAirportRequest;
import com.airline_ticketing_system.entity.Airport;
import com.airline_ticketing_system.exception.AirportException;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.repository.AirportRepository;
import com.airline_ticketing_system.service.airports.AirportService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;

    public AirportServiceImpl(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    @Override
    public DtoAirport createAirport(DtoAirportRequest dtoAirportRequest) {

        Airport airport = new Airport();
        airport.setAirportName(dtoAirportRequest.getAirportName());
        airport.setCountry(dtoAirportRequest.getCountry());
        airport.setCity(dtoAirportRequest.getCity());
        airport.setCode(dtoAirportRequest.getCode());

        if(airportRepository.findByAirportName(airport.getAirportName()).isPresent()){
            throw new AirportException(new ErrorMessage(MessageType.AIRPORT_EXISTS  , airport.getAirportName()));
        }

        Airport createdAirport = airportRepository.save(airport);

        DtoAirport dtoAirport = new DtoAirport();
        dtoAirport.setId(createdAirport.getId());
        dtoAirport.setAirportName(createdAirport.getAirportName());
        dtoAirport.setCountry(createdAirport.getCountry());
        dtoAirport.setCity(createdAirport.getCity());
        dtoAirport.setCode(createdAirport.getCode());

        return dtoAirport;
    }

    @Override
    public List<DtoAirport> getAllAirports() {

        List<Airport> airports = airportRepository.findAll();

        if (airports.isEmpty()) {
            throw new AirportException(new ErrorMessage(MessageType.AIRPORTS_LIST_EMPTY , "No airports found in the database."));
        }else{

            return airports.stream().map(airport -> {
                DtoAirport dtoAirport = new DtoAirport();
                dtoAirport.setId(airport.getId());
                dtoAirport.setAirportName(airport.getAirportName());
                dtoAirport.setCountry(airport.getCountry());
                dtoAirport.setCity(airport.getCity());
                dtoAirport.setCode(airport.getCode());
                return dtoAirport;
            }).toList();

        }
    }
}
