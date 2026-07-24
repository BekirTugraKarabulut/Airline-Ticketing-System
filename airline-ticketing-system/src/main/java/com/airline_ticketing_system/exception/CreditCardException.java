package com.airline_ticketing_system.exception;

public class CreditCardException extends BaseException {

  public CreditCardException(ErrorMessage errorMessage) {
    super(errorMessage);
  }
}
