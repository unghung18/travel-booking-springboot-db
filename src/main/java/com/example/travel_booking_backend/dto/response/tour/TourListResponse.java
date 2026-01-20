package com.example.travel_booking_backend.dto.response.tour;


import com.example.travel_booking_backend.entity.Category;
import com.example.travel_booking_backend.entity.Destination;
import com.example.travel_booking_backend.entity.Review;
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
public class TourListResponse {
    Integer id;
    String code;
    String name;
    Integer durationDays;
    Integer durationNights;
    BigDecimal basePrice;
    TourSale sale;
    String thumbnailUrl;
    List<Destination> destinations;
    List<Category> categories;
    List<Review> reviews;
    boolean isActive = true;
}
