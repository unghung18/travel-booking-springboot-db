package com.example.travel_booking_backend.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class TourInfoResponseDto {
    Integer id;
    Integer tourId;
    String departure;
    String departureTime;
    String returnTime;
    List<String> included;
    List<String> notIncluded;
    String map;

}
