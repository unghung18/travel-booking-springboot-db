package com.example.travel_booking_backend.dto.request.tour_itinerary;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourItineraryUpdateDto {
    @NotNull(message = "FIELD_REQUIRED")
    Integer id;
    
    @NotNull(message = "FIELD_REQUIRED")
    Integer tourId;

    @NotNull(message = "FIELD_REQUIRED")
    Integer dayNumber;

    @NotBlank(message = "FIELD_REQUIRED")
    String content;
    String imageUrl;
    String imageCaption;
}
