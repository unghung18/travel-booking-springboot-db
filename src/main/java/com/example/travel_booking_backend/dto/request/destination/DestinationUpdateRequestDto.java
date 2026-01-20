package com.example.travel_booking_backend.dto.request.destination;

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
public class DestinationUpdateRequestDto {

    @NotNull(message = "FIELD_REQUIRED")
    Integer id;

    @NotBlank(message = "FIELD_REQUIRED")
    String code;

    @NotBlank(message = "FIELD_REQUIRED")
    String name;

    @NotBlank(message = "FIELD_REQUIRED")
    String title;

    @NotBlank(message = "FIELD_REQUIRED")
    String bannerUrl;

    @NotBlank(message = "FIELD_REQUIRED")
    String thumbnailUrl;

    String description;
}
