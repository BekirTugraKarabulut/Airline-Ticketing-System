package com.airline_ticketing_system.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum MessageType {

    AIRLINE_NOT_FOUND("Airline Not Found", "The requested airline could not be found.", HttpStatus.NOT_FOUND),
    AIRLINE_EXISTS("Airline Exists", "An airline with the same name already exists.", HttpStatus.BAD_REQUEST),
    AIRLINES_LIST_EMPTY("Airlines List Empty", "No airlines found in the system.", HttpStatus.NOT_FOUND),
    AIRPORT_NOT_FOUND("Airport Not Found", "The requested airport could not be found.", HttpStatus.NOT_FOUND),
    AIRPORT_EXISTS("Airport Exists", "An airport with the same name already exists.", HttpStatus.BAD_REQUEST),
    AIRPORTS_LIST_EMPTY("Airports List Empty", "No airports found in the system.", HttpStatus.NOT_FOUND),
    AIRPORT_DEPERTURE_ARRIVAL_SAME("Airport Departure and Arrival Same", "Departure and arrival airports cannot be the same.", HttpStatus.BAD_REQUEST),
    INVALID_TIME_EXCEPTION("Invalid Time Exception", "Departure time must be before arrival time.", HttpStatus.BAD_REQUEST),
    ROUTE_NOT_FOUND("Route Not Found", "The requested route could not be found.", HttpStatus.NOT_FOUND),
    ROUTES_LIST_EMPTY("Routes List Empty", "No routes found in the system.", HttpStatus.NOT_FOUND),
    FLIGHT_NOT_FOUND("Flight Not Found", "The requested flight could not be found.", HttpStatus.NOT_FOUND),
    FLIGHT_NULL("Flight Null", "The flight object cannot be null.", HttpStatus.BAD_REQUEST),
    FLIGHT_FULL("Flight Full", "The flight is full. No more tickets can be booked.", HttpStatus.BAD_REQUEST),
    FLIGHT_BASE_BIGGER_THAN_ZERO("Flight Base Price Bigger Than Zero", "The base price of the flight must be greater than zero.", HttpStatus.BAD_REQUEST),
    FLIGHT_CAPACITY_BIGGER_THAN_ZERO("Flight Capacity Bigger Than Zero", "The capacity of the flight must be greater than zero.", HttpStatus.BAD_REQUEST),
    FLIGHT_SOLD_SEATS_NOT_NEGATIVE("Flight Sold Seats Not Negative", "The number of sold seats cannot be negative.", HttpStatus.BAD_REQUEST),
    CREDIT_CARD_NOT_EMPTY("Credit Card Not Empty", "Credit card number cannot be empty.", HttpStatus.BAD_REQUEST),
    CREDIT_CARD_INVALID_CHARACTERS("Credit Card Invalid Characters", "Credit card number contains invalid characters.", HttpStatus.BAD_REQUEST),
    CREDIT_CARD_INVALID_LENGTH("Credit Card Invalid Length", "Credit card number must contain 16 digits.", HttpStatus.BAD_REQUEST),
    TCKN_INVALID("TCKN Invalid", "The provided TCKN is invalid.", HttpStatus.BAD_REQUEST),
    NO_SEAT_FOUND_FOR_FLIGHT("No Seat Found For Flight", "No available seat number found for the flight.", HttpStatus.BAD_REQUEST),
    TICKET_NOT_FOUND("Ticket Not Found", "The requested ticket could not be found." , HttpStatus.NOT_FOUND);

    private String name;
    private String message;
    private HttpStatus httpStatus;

    MessageType(String name, String message, HttpStatus httpStatus) {
        this.name = name;
        this.message = message;
        this.httpStatus = httpStatus;
    }


}

