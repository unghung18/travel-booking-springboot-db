package com.example.travel_booking_backend.dto.request.destination_section;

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
public class DestinationSectionUpdateRequestDto {

    @NotNull(message = "FIELD_REQUIRED")
    Integer id;

    @NotNull(message = "FIELD_REQUIRED")
    Integer destinationId;

    @NotBlank(message = "FIELD_REQUIRED")
    String title;

    @NotBlank(message = "FIELD_REQUIRED")
    String description;

    String url;
}
