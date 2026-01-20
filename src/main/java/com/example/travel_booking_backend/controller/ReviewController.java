package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.review.ReviewCreateDto;
import com.example.travel_booking_backend.dto.request.review.ReviewUpdateDto;
import com.example.travel_booking_backend.dto.response.ReviewResponseDto;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.IdResponseDto;
import com.example.travel_booking_backend.service.impl.ReviewServiceImpl;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReviewController {

    ReviewServiceImpl reviewService;

    @PostMapping("")
    BaseResponseDto<IdResponseDto> create(@Valid @RequestBody ReviewCreateDto request) {
        return BaseResponseDto.success(IdResponseDto.builder()
                .id(reviewService.create(request))
                .build());
    }

    @PutMapping("")
    BaseResponseDto<Integer> update(@Valid @RequestBody ReviewUpdateDto request) {
        return BaseResponseDto.success(reviewService.update(request));
    }

    @DeleteMapping("/{id}")
    BaseResponseDto delete(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        reviewService.delete(id);
        return BaseResponseDto.success(null);
    }

    @GetMapping("/{id}")
    BaseResponseDto<ReviewResponseDto> detail(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        return BaseResponseDto.success(reviewService.detail(id));
    }


}
