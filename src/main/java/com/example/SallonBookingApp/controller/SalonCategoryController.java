package com.example.SallonBookingApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SallonBookingApp.model.Category;
import com.example.SallonBookingApp.payload.dto.SalonDTO;
import com.example.SallonBookingApp.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories/salon-owner")
public class SalonCategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> createSalonCategory(@RequestBody Category category) {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);
        Category createdSalonCategory = categoryService.saveCategory(category, salonDTO);
        return ResponseEntity.ok(createdSalonCategory);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<String> deleteSalonCategory(@PathVariable Long categoryId) throws Exception {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        categoryService.deleteCategoryById(categoryId, salonDTO.getId());
        return ResponseEntity.ok("Category deleted successfully");
    }

}
