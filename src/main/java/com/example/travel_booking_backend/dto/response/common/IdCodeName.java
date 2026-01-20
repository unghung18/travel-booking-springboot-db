package com.example.travel_booking_backend.dto.response.common;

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
public class IdCodeName {

    @NotNull(message = "FIELD_REQUIRED")
    Integer id;
    String code;
    String name;
}
