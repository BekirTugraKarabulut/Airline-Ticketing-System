package com.airline_ticketing_system.repository;

import com.airline_ticketing_system.entity.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long> {

    Optional<Airline> findByName(String name);

    Optional<Airline> findById(Long id);

}
