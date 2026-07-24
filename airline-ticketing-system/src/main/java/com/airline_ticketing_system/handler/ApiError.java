package com.airline_ticketing_system.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiError<T> {

    private HttpStatus httpStatus;

    private String hostName;

    private T message;

    private Exception<T> exception;

}
