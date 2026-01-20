package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.destination.DestinationCreateRequestDto;
import com.example.travel_booking_backend.dto.request.destination.DestinationUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.IdResponseDto;
import com.example.travel_booking_backend.dto.response.common.PageResponse;
import com.example.travel_booking_backend.entity.Destination;
import com.example.travel_booking_backend.service.DestinationService;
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
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DestinationController {

    DestinationService destinationService;

    @PostMapping("")
    BaseResponseDto<IdResponseDto> create(@Valid @RequestBody DestinationCreateRequestDto request) {
        return BaseResponseDto.success(IdResponseDto.builder()
                .id(destinationService.create(request))
                .build());
    }

    @GetMapping("/list")
    PageResponse<Destination> getList(@RequestParam(required = false) String search, @ParameterObject Pageable pageable) {
        Page<Destination> page = destinationService.getList(search, pageable);

        return PageResponse.<Destination>builder()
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
    BaseResponseDto<Integer> update(@Valid @RequestBody DestinationUpdateRequestDto request) {
        return BaseResponseDto.success(destinationService.update(request));
    }

    ;

    @DeleteMapping("/{id}")
    BaseResponseDto delete(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        destinationService.delete(id);
        return BaseResponseDto.success(null);
    }

    ;

    @GetMapping("/{id}")
    BaseResponseDto<DestinationResponseDto> detail(@PathVariable @NotNull(message = "FIELD_REQUIRED") Integer id) {
        return BaseResponseDto.success(destinationService.detail(id));
    }

    ;

}
