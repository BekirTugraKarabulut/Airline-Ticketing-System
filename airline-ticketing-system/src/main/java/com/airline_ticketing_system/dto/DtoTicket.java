package com.airline_ticketing_system.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DtoTicket {

    private String airlineName;

    private String airlineCode;

    private String departureAirport;

    private String arrivalAirport;

    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    private String tckn;

    private String passengerName;

    private String passengerSurname;

    private String ticketNumber;

    private String seatNumber;

    private BigDecimal price;

    private String maskedCreditCardNumber;

    private LocalDateTime purchaseDate;

}
