package com.example.SallonBookingApp.service;

import java.util.List;

import com.example.SallonBookingApp.model.Salon;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.payload.dto.UserDTO;

public interface SalonService {
    Salon createSalon(SalonDTO salon, UserDTO user);

    Salon updateSalon(Long id, SalonDTO salon, UserDTO user) throws Exception;

    Salon getSalonById(Long id) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonsByOwnerId(Long ownerId) throws Exception;

    List<Salon> searchSalonsByCity(String city);

    // void deleteSalon(Long id);
}
