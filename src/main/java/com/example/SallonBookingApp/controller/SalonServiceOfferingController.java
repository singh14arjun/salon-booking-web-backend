package com.example.SallonBookingApp.controller;

import com.example.SallonBookingApp.model.ServiceOffering;
import com.example.SallonBookingApp.payload.dto.CategoryDTO;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.payload.dto.ServiceOfferingDTO;
import com.example.SallonBookingApp.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(@RequestBody ServiceOfferingDTO serviceOfferingDTO)
    {
        SalonDTO salonDTO=new SalonDTO();
        salonDTO.setId(1L);
        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setId(serviceOfferingDTO.getCategoryId());

    ServiceOffering serviceOffering=serviceOfferingService.createService(salonDTO,serviceOfferingDTO,categoryDTO);

    return  ResponseEntity.ok(serviceOffering);
    }

    @PostMapping("/{serviceId}")
    public ResponseEntity<ServiceOffering> updateService(
            @PathVariable Long serviceId,
            @RequestBody ServiceOffering serviceOffering)
            throws Exception
    {
        SalonDTO salonDTO=new SalonDTO();
        salonDTO.setId(1L);
        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setId(serviceOffering.getCategoryId());

        ServiceOffering serviceOfferings=serviceOfferingService.updateService(serviceId,serviceOffering);

        return  ResponseEntity.ok(serviceOfferings);
    }
}
