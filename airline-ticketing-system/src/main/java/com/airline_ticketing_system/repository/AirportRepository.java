package com.airline_ticketing_system.repository;

import com.airline_ticketing_system.entity.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {

    Optional<Airport> findByAirportName(String airportName);

    Optional<Airport> findById(Long id);

}
