package com.airline_ticketing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoAirport {

    private Long id;

    private String airportName;

    private String country;

    private String city;

    private String code;

}
