package com.airline_ticketing_system.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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

    @Positive
    @NotNull
    private Integer distanceKm;

}
