package com.airline_ticketing_system.exception;

public class FlightException extends BaseException {

    public FlightException(ErrorMessage errorMessage) {
        super(errorMessage);
    }
}
