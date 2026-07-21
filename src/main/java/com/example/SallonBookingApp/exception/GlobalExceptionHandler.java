package com.example.SallonBookingApp.exception;

import com.example.SallonBookingApp.payload.response.ExceptionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.http.HttpResponse;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> ExceptionHandler(Exception exception , WebRequest request){

        ExceptionResponse exceptionResponse=new ExceptionResponse(
        exception.getMessage(),
        request.getDescription(false), LocalDateTime.now());

        return  ResponseEntity.ok(exceptionResponse);
    }
}
