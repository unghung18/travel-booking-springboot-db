package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.tour.TourCreateDto;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.IdResponseDto;
import com.example.travel_booking_backend.dto.response.common.PageResponse;
import com.example.travel_booking_backend.dto.response.tour.TourResponseDto;
import com.example.travel_booking_backend.service.TourService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TourController {

    TourService tourService;

    @PostMapping("")
    BaseResponseDto<IdResponseDto> create(@Valid @RequestBody TourCreateDto requestDto) {
        return BaseResponseDto.success(IdResponseDto.builder()
                .id(tourService.create(requestDto))
                .build());
    }

    @GetMapping("/list")
    PageResponse<TourResponseDto> getList(@RequestParam(required = false) String search,
                                          @RequestParam(required = false) List<Integer> destinationIds,
                                          Pageable pageable) {

        Page<TourResponseDto> page = tourService.getList(search, destinationIds, pageable);
        return PageResponse.<TourResponseDto>builder()
                .code(1000)
                .message("Thành công!")
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }

    @DeleteMapping("/{id}")
    BaseResponseDto delete(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        tourService.delete(id);
        return BaseResponseDto.success(null);
    }

    @GetMapping("/{id}")
    BaseResponseDto<TourResponseDto> detail(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        return BaseResponseDto.success(tourService.detail(id));
    }


}
