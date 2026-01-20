package com.example.travel_booking_backend.dto.request.tour;

import com.example.travel_booking_backend.dto.request.tour_info.TourInfoCreateDto;
import com.example.travel_booking_backend.dto.response.common.IdCodeName;
import com.example.travel_booking_backend.entity.TourItinerary;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
public class TourCreateDto {

    @NotBlank(message = "FIELD_REQUIRED")
    String code;

    @NotBlank(message = "FIELD_REQUIRED")
    String name;

    String summary;
    String description;
    Integer durationDays;
    Integer durationNights;
    BigDecimal basePrice;
    Integer maxPeople;
    Integer minAge;

    private List<String> imageUrls;

    @NotBlank(message = "FIELD_REQUIRED")
    String thumbnailUrl;

    TourInfoCreateDto info;

    @Valid
    List<IdCodeName> destinations;

    @Valid
    @NotEmpty(message = "FIELD_REQUIRED")
    List<IdCodeName> categories;

    List<TourItinerary> itineraries;

    boolean isActive;
    boolean isFeatured;
}
