package com.example.SallonBookingApp.exception;

import com.example.SallonBookingApp.model.User;

public class UserException extends RuntimeException {

    public UserException(String message) {
        super(message);
    }

}
