package com.airline_ticketing_system.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BaseException extends RuntimeException {

    private final ErrorMessage errorMessage;

    public BaseException(ErrorMessage errorMessage) {
        super(errorMessage.prepareErrorMessage());
        this.errorMessage = errorMessage;
    }

    public HttpStatus getHttpStatus() {
        return errorMessage
                .getMessageType()
                .getHttpStatus();
    }
}