package com.airline_ticketing_system.service.airline.impl;

import com.airline_ticketing_system.dto.DtoAirline;
import com.airline_ticketing_system.dto.DtoAirlineRequest;
import com.airline_ticketing_system.entity.Airline;
import com.airline_ticketing_system.exception.AirlineException;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import com.airline_ticketing_system.repository.AirlineRepository;
import com.airline_ticketing_system.service.airline.AirlineService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirlineServiceImpl implements AirlineService {

    private final AirlineRepository airlineRepository;

    public AirlineServiceImpl(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    @Override
    public DtoAirline createAirline(DtoAirlineRequest dtoAirlineRequest) {

        Airline airline = new Airline();
        airline.setName(dtoAirlineRequest.getName());
        airline.setCode(dtoAirlineRequest.getCode());

        if(airlineRepository.findByName(airline.getName()).isPresent()){
            throw new AirlineException(new ErrorMessage(MessageType.AIRLINE_EXISTS , airline.getName()));
        }

        Airline dbAirline = airlineRepository.save(airline);

        DtoAirline dtoAirline = new DtoAirline();
        dtoAirline.setId(dbAirline.getId());
        dtoAirline.setName(dbAirline.getName());
        dtoAirline.setCode(dbAirline.getCode());

        return dtoAirline;
    }

    @Override
    public List<DtoAirline> getAllAirlines() {

        List<Airline> airlines = airlineRepository.findAll();

        if(airlines.isEmpty()){
            throw new AirlineException(new ErrorMessage(MessageType.AIRLINES_LIST_EMPTY, "No airlines found in the database."));
        }else{

            return airlines.stream().map(airline -> {
                DtoAirline dtoAirline = new DtoAirline();
                dtoAirline.setId(airline.getId());
                dtoAirline.setName(airline.getName());
                dtoAirline.setCode(airline.getCode());
                return dtoAirline;
            }).toList();

        }
    }
}
