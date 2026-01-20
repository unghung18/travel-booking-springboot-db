package com.example.travel_booking_backend.dto.response;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class TourItineraryResponseDto {
    Integer id;
    Integer tourId;
    Integer dayNumber;
    String content;
    String imageUrl;
    String imageCaption;

}
