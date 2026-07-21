package com.example.SallonBookingApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeControllerHandler {

    @GetMapping
    public String Message(){
        return "Hello Good morning";
    }
}
