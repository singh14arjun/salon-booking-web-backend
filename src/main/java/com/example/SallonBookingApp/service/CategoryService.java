package com.example.SallonBookingApp.service;

import com.example.SallonBookingApp.model.Category;
import com.example.SallonBookingApp.model.Salon;
import com.example.SallonBookingApp.payload.dto.SalonDTO;

import java.util.Set;

public interface CategoryService {

    Category saveCategory(Category category, SalonDTO salonDTO);
    Set<Category> getAllCategoriesBySalon(Long id);
    Category getCategoryById(Long id) throws Exception;
    void deleteCategoryById(Long id,Long salonId) throws Exception;
}
