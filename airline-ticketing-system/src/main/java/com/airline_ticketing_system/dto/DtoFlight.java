package com.airline_ticketing_system.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DtoFlight {

    private Long id;

    private String airlineName;

    private String departureAirportName;

    private String arrivalAirportName;

    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    private Integer capacity;

    private BigDecimal basePrice;

    private Integer soldSeats;

}
