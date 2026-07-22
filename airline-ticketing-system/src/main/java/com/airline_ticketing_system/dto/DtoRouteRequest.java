package com.airline_ticketing_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoRouteRequest {

    @NotNull
    private Long departureAirport;

    @NotNull
    private Long arrivalAirport;

    @NotNull
    private Integer distanceKm;

}
