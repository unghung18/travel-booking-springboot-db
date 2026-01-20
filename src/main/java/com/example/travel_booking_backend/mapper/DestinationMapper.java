package com.example.travel_booking_backend.mapper;

import com.example.travel_booking_backend.dto.request.destination.DestinationCreateRequestDto;
import com.example.travel_booking_backend.dto.request.destination.DestinationUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.dto.response.DestinationSectionResponseDto;
import com.example.travel_booking_backend.entity.Destination;
import com.example.travel_booking_backend.entity.DestinationSection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DestinationMapper {

    Destination toEntity(DestinationCreateRequestDto request);
    DestinationResponseDto toResponse(Destination destination);
    DestinationSectionResponseDto toDto(DestinationSection section);

    @Mapping(target = "id", ignore = true) // id không bị ghi đè
    void updateFromDto(DestinationUpdateRequestDto dto, @MappingTarget Destination entity);
}
