package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.category.CategoryCreateDto;
import com.example.travel_booking_backend.dto.request.category.CategoryUpdateDto;
import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.entity.Category;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.repository.CategoryRepository;
import com.example.travel_booking_backend.service.CategoryService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryServiceImpl implements CategoryService {
    CategoryRepository categoryRepository;

    public Page<Category> getList(String search, Pageable pageable) {
        Page<Category> categories;

        if (search == null || search.isBlank()) categories = categoryRepository.findAll(pageable);
        else categories = categoryRepository.findByNameContaining(search, pageable);

        return categories;
    }

    // Cần transactional để khi insert destination OK nhưng insert section FAIL → rollback
    @Transactional
    public Integer create(CategoryCreateDto requestDto) {

        if (categoryRepository.existsByName(requestDto.getName())) throw new AppException(ErrorCode.INVALID_NAME);

        Category category = Category.builder()
                .name(requestDto.getName())
                .description(requestDto.getDescription())
                .build();

        return categoryRepository.save(category).getId();
    }

    public Integer update(CategoryUpdateDto requestDto) {
        Category category = categoryRepository.findById(requestDto.getId()).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        if (categoryRepository.existsByName(requestDto.getName())) throw new AppException(ErrorCode.INVALID_NAME);

        category.setName(requestDto.getName());
        category.setDescription(requestDto.getDescription());

        return categoryRepository.save(category).getId();
    }

    public void delete(Integer id) {
        if (categoryRepository.existsById(id)) categoryRepository.deleteById(id);
        else throw new AppException(ErrorCode.NOT_EXISTED);
    }

    public CategoryResponseDto detail(Integer id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));


        return new CategoryResponseDto(
                category.getId(),
                category.getName(),
                category.getDescription());
    }
}
