package com.example.travel_booking_backend.dto.response.common;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class IdResponseDto {

    Integer id;
}
