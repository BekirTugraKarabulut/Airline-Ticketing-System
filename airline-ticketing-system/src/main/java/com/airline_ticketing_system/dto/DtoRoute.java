package com.airline_ticketing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoRoute {

    private Long id;

    private String departureAirportName;

    private String arrivalAirportName;

    private Integer distanceKm;

}
