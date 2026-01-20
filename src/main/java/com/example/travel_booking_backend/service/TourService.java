package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.tour.TourCreateDto;
import com.example.travel_booking_backend.dto.response.tour.TourResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TourService {

    Page<TourResponseDto> getList(String search, List<Integer> destinationIds, Pageable pageable);

    Integer create(TourCreateDto requestDto);

    //
//    Integer update(TourUpdateDto requestDto);
//
    TourResponseDto detail(Integer id);

    //
    void delete(Integer id);
}
