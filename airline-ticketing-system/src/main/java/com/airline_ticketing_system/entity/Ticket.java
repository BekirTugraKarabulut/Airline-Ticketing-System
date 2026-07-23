package com.airline_ticketing_system.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Schema(name = "Ticket", description = "Represents a ticket for a flight in the airline ticketing system.")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private Long ticketId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", nullable = false , referencedColumnName = "flight_id")
    private Flight flight;

    @Column(name = "tckn", nullable = false , length = 11)
    private String tckn;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "passenger_surname", nullable = false)
    private String passengerSurname;

    @Column(name = "ticket_number", nullable = false, unique = true)
    private String ticketNumber;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "masked_credit_card_number", nullable = false)
    private String maskedCreditCardNumber;

    @Column(name = "purchase_date", nullable = false)
    private LocalDateTime purchaseDate;

}
