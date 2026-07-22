package com.example.SallonBookingApp.service;

import com.example.SallonBookingApp.model.ServiceOffering;
import com.example.SallonBookingApp.payload.dto.CategoryDTO;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.payload.dto.ServiceOfferingDTO;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDTO salonDTO, ServiceOfferingDTO serviceOfferingDTO, CategoryDTO categoryDTO);

 ServiceOffering   updateService(Long serviceId,ServiceOffering serviceOffering) throws  Exception;

 Set<ServiceOffering> getAllServiceBySalonId(Long salonId,Long categoryId);

 Set<ServiceOffering> getServicesByIds(Set<Long> ids);

ServiceOffering getServiceById(Long id) throws Exception;
}
