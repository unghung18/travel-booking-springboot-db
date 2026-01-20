package com.example.travel_booking_backend.dto.request.review;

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
public class ReviewUpdateDto {

    @NotNull(message = "FIELD_REQUIRED")
    Integer id;

    @NotNull(message = "FIELD_REQUIRED")
    Integer rating;

    String comment;
}
