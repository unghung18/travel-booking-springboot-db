package com.example.travel_booking_backend.mapper;

import com.example.travel_booking_backend.dto.request.category.CategoryCreateDto;
import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryCreateDto request);

    CategoryResponseDto toResponse(Category category);
}
