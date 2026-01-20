package com.example.travel_booking_backend.dto.request.review;

import com.example.travel_booking_backend.enums.CommentType;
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
public class ReviewCreateDto {

    @NotNull(message = "FIELD_REQUIRED")
    Integer tourId;
    @NotNull(message = "FIELD_REQUIRED")
    Integer userId;

    @NotNull(message = "FIELD_REQUIRED")
    Integer rating;

    String comment;

    @NotBlank(message = "FIELD_REQUIRED")
    CommentType type;
}
