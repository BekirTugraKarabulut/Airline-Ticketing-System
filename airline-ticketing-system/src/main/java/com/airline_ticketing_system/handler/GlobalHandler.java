package com.airline_ticketing_system.handler;

import com.airline_ticketing_system.exception.BaseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;

@ControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiError> globalHandler(BaseException baseException, WebRequest request) {

        return ResponseEntity.badRequest().body(createApiError(baseException.getMessage(),  baseException.getHttpStatus() , request));
    }

    public <T> ApiError<T> createApiError(T message , HttpStatus httpStatus , WebRequest request){

        ApiError<T> apiError = new ApiError<>();
        apiError.setHostName(getHostName());
        apiError.setMessage(message);
        apiError.setHttpStatus(httpStatus);

        Exception<T> exception = new Exception<>();
        exception.setPath(request.getDescription(false));

        apiError.setException(exception);
        return apiError;
    }

    public String getHostName(){

        try {
            String hostName = InetAddress.getLocalHost().getHostName();
            return hostName;
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }

    }

}
