package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.destination.DestinationCreateRequestDto;
import com.example.travel_booking_backend.dto.request.destination.DestinationUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.entity.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DestinationService {

    Page<Destination> getList(String search, Pageable pageable);
    Integer create(DestinationCreateRequestDto request);
    Integer update(DestinationUpdateRequestDto request);
    void delete(Integer id);
    DestinationResponseDto detail(Integer id);
}
