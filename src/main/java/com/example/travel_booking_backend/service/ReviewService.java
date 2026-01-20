package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.review.ReviewCreateDto;
import com.example.travel_booking_backend.dto.request.review.ReviewUpdateDto;
import com.example.travel_booking_backend.dto.response.ReviewResponseDto;

public interface ReviewService {


    Integer create(ReviewCreateDto request);

    Integer update(ReviewUpdateDto request);

    void delete(Integer id);

    ReviewResponseDto detail(Integer id);
}
