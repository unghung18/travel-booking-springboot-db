package com.example.travel_booking_backend.dto.request.tour_info;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourInfoUpdateDto {
    @NotNull(message = "FIELD_REQUIRED")
    Integer id;

    @NotNull(message = "FIELD_REQUIRED")
    Integer tourId;

    String departure;
    String departureTime;
    String returnTime;
    List<String> included;
    List<String> notIncluded;
    String map;
}
