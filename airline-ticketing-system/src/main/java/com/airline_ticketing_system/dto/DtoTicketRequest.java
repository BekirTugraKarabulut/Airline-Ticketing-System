package com.airline_ticketing_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoTicketRequest {

    @NotNull
    private Long flightId;

    @NotBlank
    @Size(min = 11, max = 11)
    @Pattern(regexp = "\\d{11}")
    private String tckn;

    @NotBlank
    private String passengerName;

    @NotBlank
    private String passengerSurname;

    @NotBlank
    private String creditCardNumber;

    @NotBlank
    @Pattern(regexp = "\\d{3}")
    private String cvv;

    @NotBlank
    @Pattern( regexp = "(0[1-9]|1[0-2])/(2[6-9]|[3-9]\\d)" , message = "Credit card date must be in the format MM/YY")
    private String creditCardDate;

}
