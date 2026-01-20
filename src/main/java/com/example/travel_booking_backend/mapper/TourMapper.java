package com.example.travel_booking_backend.mapper;

import com.example.travel_booking_backend.dto.request.tour.TourCreateDto;
import com.example.travel_booking_backend.dto.response.tour.TourResponseDto;
import com.example.travel_booking_backend.entity.Tour;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TourMapper {

    @Mapping(target = "imageUrls", ignore = true)
    TourResponseDto toResponse(Tour tour);

    @Mapping(target = "imageUrls", ignore = true)
    Tour toEntity(TourCreateDto requestDto);
}
