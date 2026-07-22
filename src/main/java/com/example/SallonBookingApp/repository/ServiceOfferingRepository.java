package com.example.SallonBookingApp.repository;

import com.example.SallonBookingApp.model.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering ,Long> {

    Set<ServiceOffering> findBySalonId(Long salonId);
}
