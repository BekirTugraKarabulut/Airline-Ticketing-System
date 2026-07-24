package com.airline_ticketing_system.exception;

public class AirlineException extends BaseException {

  public AirlineException(ErrorMessage errorMessage) {
    super(errorMessage);
  }

}
