package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.category.CategoryCreateDto;
import com.example.travel_booking_backend.dto.request.category.CategoryUpdateDto;
import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.IdResponseDto;
import com.example.travel_booking_backend.dto.response.common.PageResponse;
import com.example.travel_booking_backend.entity.Category;
import com.example.travel_booking_backend.service.impl.CategoryServiceImpl;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryController {
    CategoryServiceImpl categoryService;

    @PostMapping("")
    BaseResponseDto<IdResponseDto> create(@Valid @RequestBody CategoryCreateDto request) {
        return BaseResponseDto.success(IdResponseDto.builder()
                .id(categoryService.create(request))
                .build());
    }

    @GetMapping("/list")
    PageResponse<Category> getList(@RequestParam(required = false) String search, @ParameterObject Pageable pageable) {
        Page<Category> page = categoryService.getList(search, pageable);

        return PageResponse.<Category>builder()
                .code(1000)
                .message("Thành công!")
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }

    @PutMapping("")
    BaseResponseDto<Integer> update(@Valid @RequestBody CategoryUpdateDto request) {
        return BaseResponseDto.success(categoryService.update(request));
    }

    ;

    @DeleteMapping("/{id}")
    BaseResponseDto delete(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        categoryService.delete(id);
        return BaseResponseDto.success(null);
    }

    ;

    @GetMapping("/{id}")
    BaseResponseDto<CategoryResponseDto> detail(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        return BaseResponseDto.success(categoryService.detail(id));
    }

    ;


}
