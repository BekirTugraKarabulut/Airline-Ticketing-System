package com.airline_ticketing_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoAirportRequest {

    private Long id;

    @NotBlank
    private String airportName;

    @NotBlank
    private String country;

    @NotBlank
    private String city;

    @Size(min = 3 , max = 3)
    private String code;

}
