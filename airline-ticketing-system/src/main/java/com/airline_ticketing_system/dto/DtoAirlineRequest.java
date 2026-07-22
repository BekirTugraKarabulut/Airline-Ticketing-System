package com.airline_ticketing_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoAirlineRequest {

    private Long id;

    @NotBlank
    private String name;

    @Size(min = 2 , max = 3)
    private String code;

}
