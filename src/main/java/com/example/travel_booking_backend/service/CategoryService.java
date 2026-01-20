package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.category.CategoryCreateDto;
import com.example.travel_booking_backend.dto.request.category.CategoryUpdateDto;
import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<Category> getList(String search, Pageable pageable);

    Integer create(CategoryCreateDto request);

    Integer update(CategoryUpdateDto request);

    void delete(Integer id);

    CategoryResponseDto detail(Integer id);

}
