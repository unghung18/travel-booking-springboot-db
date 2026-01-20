package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.review.ReviewCreateDto;
import com.example.travel_booking_backend.dto.request.review.ReviewUpdateDto;
import com.example.travel_booking_backend.dto.response.ReviewResponseDto;
import com.example.travel_booking_backend.entity.Review;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.repository.ReviewRepository;
import com.example.travel_booking_backend.service.ReviewService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReviewServiceImpl implements ReviewService {

    ReviewRepository reviewRepository;

    @Transactional
    public Integer create(ReviewCreateDto requestDto) {

        Review review = Review.builder()
                .tourId(requestDto.getTourId())
                .userId(requestDto.getUserId())
                .rating(requestDto.getRating())
                .comment(requestDto.getComment())
                .build();

        return reviewRepository.save(review).getId();
    }

    public Integer update(ReviewUpdateDto requestDto) {
        Review review = reviewRepository.findById(requestDto.getId()).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        review.setRating(requestDto.getRating());
        review.setComment(requestDto.getComment());

        return reviewRepository.save(review).getId();
    }

    public void delete(Integer id) {
        if (reviewRepository.existsById(id)) reviewRepository.deleteById(id);
        else throw new AppException(ErrorCode.NOT_EXISTED);
    }

    public ReviewResponseDto detail(Integer id) {
        Review review = reviewRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.NOT_EXISTED));

        return ReviewResponseDto.builder()
                .id(review.getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .build();
    }
}
