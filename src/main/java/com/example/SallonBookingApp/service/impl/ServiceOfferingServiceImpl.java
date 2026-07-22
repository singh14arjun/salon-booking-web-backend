package com.example.SallonBookingApp.service.impl;

import com.example.SallonBookingApp.model.ServiceOffering;
import com.example.SallonBookingApp.payload.dto.CategoryDTO;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.payload.dto.ServiceOfferingDTO;
import com.example.SallonBookingApp.repository.ServiceOfferingRepository;
import com.example.SallonBookingApp.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceOfferingServiceImpl implements ServiceOfferingService {


    private final ServiceOfferingRepository serviceOfferingRepository;

    @Override
    public ServiceOffering createService(
            SalonDTO salonDTO,
            ServiceOfferingDTO serviceOfferingDTO,
            CategoryDTO categoryDTO) {

        ServiceOffering serviceOffering=new ServiceOffering();
        serviceOffering.setCategoryId(serviceOfferingDTO.getCategoryId());
        serviceOffering.setDescription(serviceOfferingDTO.getDescription());
        serviceOffering.setDuration(serviceOfferingDTO.getDuration());
        serviceOffering.setImage(serviceOfferingDTO.getImage());
        serviceOffering.setName(serviceOfferingDTO.getName());
        serviceOffering.setPrice(serviceOfferingDTO.getPrice());
        serviceOffering.setSalonId(serviceOfferingDTO.getSalonId());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId,
                                         ServiceOffering serviceOffering)
            throws  Exception {
            ServiceOffering serviceOfferingExist=serviceOfferingRepository.findById(serviceId).orElse(null);
        if(serviceOfferingExist == null){
            throw  new Exception("Service not exits");
        }

        serviceOfferingExist.setDescription(serviceOffering.getDescription());
        serviceOfferingExist.setDuration(serviceOffering.getDuration());
        serviceOfferingExist.setImage(serviceOffering.getImage());
        serviceOfferingExist.setName(serviceOffering.getName());
        serviceOfferingExist.setPrice(serviceOffering.getPrice());
        serviceOfferingExist.setSalonId(serviceOffering.getSalonId());

        return serviceOfferingRepository.save(serviceOfferingExist);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {

        Set<ServiceOffering> offeringServices=serviceOfferingRepository
                .findBySalonId(salonId);
        if(offeringServices !=null){
            offeringServices.stream().filter((service) -> service.getCategoryId() !=null &&
                    service.getCategoryId() == categoryId).collect(Collectors.toSet());
        }
        return offeringServices;
    }

    @Override
    public Set<ServiceOffering> getServicesByIds(Set<Long> ids) {
       List<ServiceOffering> serviceOfferingList =serviceOfferingRepository.findAllById(ids);
        return new HashSet<>(serviceOfferingList);
    }

    @Override
    public ServiceOffering getServiceById(Long id)throws  Exception {
       ServiceOffering serviceOffering=serviceOfferingRepository.findById(id).orElse(null);
       if(serviceOffering == null){
         throw new Exception("service not exist with id : "+id);
       }
       return serviceOffering;
    }
}
