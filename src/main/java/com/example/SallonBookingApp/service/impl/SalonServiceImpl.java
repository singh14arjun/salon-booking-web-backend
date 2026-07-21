package com.example.SallonBookingApp.service.impl;

import com.example.SallonBookingApp.model.Salon;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.payload.dto.UserDTO;
import com.example.SallonBookingApp.repository.SalonRepository;
import com.example.SallonBookingApp.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO requestSalon, UserDTO user) {
        Salon salon = new Salon();
        salon.setName(requestSalon.getName());
        salon.setAddress(requestSalon.getAddress());
        salon.setCity(requestSalon.getCity());
        salon.setPhoneNumber(requestSalon.getPhoneNumber());
        salon.setEmail(requestSalon.getEmail());
        salon.setOwnerId(user.getId());
        salon.setImages(requestSalon.getImages());
        salon.setOpenTime(requestSalon.getOpenTime());
        salon.setCloseTime(requestSalon.getCloseTime());

        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(Long id, SalonDTO salon, UserDTO user) throws Exception {
        Salon existingSalon = salonRepository.findById(id).orElse(null);
        if (existingSalon == null) {
            throw new Exception("Salon not exist");
        }
        if (existingSalon.getOwnerId() == null || !existingSalon.getOwnerId().equals(user.getId())) {
            throw new Exception("You are not authorized");
        }

        existingSalon.setName(salon.getName());
        existingSalon.setAddress(salon.getAddress());
        existingSalon.setCity(salon.getCity());
        existingSalon.setPhoneNumber(salon.getPhoneNumber());
        existingSalon.setEmail(salon.getEmail());
        existingSalon.setImages(salon.getImages());
        existingSalon.setOpenTime(salon.getOpenTime());
        existingSalon.setCloseTime(salon.getCloseTime());

        return salonRepository.save(existingSalon);
    }

    @Override
    public Salon getSalonById(Long id) throws Exception {
        Salon salon = salonRepository.findById(id).orElse(null);
        if (salon != null) {
            return salon;
        }
        throw new Exception("Salon not exist");
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonsByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonsByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
