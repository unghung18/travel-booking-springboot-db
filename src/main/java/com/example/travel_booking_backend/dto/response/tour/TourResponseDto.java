package com.example.travel_booking_backend.dto.response.tour;

import com.example.travel_booking_backend.dto.response.CategoryResponseDto;
import com.example.travel_booking_backend.dto.response.DestinationResponseDto;
import com.example.travel_booking_backend.dto.response.TourInfoResponseDto;
import com.example.travel_booking_backend.entity.Review;
import com.example.travel_booking_backend.entity.TourItinerary;
import com.example.travel_booking_backend.entity.TourSale;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourResponseDto {

    Integer id;
    String code;
    String name;
    String summary;
    String description;
    Integer durationDays;
    Integer durationNights;
    BigDecimal basePrice;
    Integer maxPeople;
    Integer minAge;
    boolean isActive = true;
    TourSale sale;
    boolean isFeatured;
    List<String> imageUrls;
    String thumbnailUrl;
    List<DestinationResponseDto> destinations;
    List<CategoryResponseDto> categories;
    TourInfoResponseDto info;
    List<Review> reviews;
    List<TourItinerary> itineraries;
}
