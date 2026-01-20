package com.example.travel_booking_backend.dto.request.category;

import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryUpdateDto {

    @NotBlank(message = "FIELD_REQUIRED")
    Integer id;

    @NotBlank(message = "FIELD_REQUIRED")
    String name;

    String description;
}
