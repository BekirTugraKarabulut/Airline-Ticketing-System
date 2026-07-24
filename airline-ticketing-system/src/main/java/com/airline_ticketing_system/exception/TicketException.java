package com.airline_ticketing_system.exception;

public class TicketException extends BaseException {

  public TicketException(ErrorMessage errorMessage) {
    super(errorMessage);
  }

}
