package com.example.travel_booking_backend.dto.request.tour;

import com.example.travel_booking_backend.entity.Destination;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourUpdateDto {
    @NotNull(message = "FIELD_REQUIRED")
    Integer id;

    @NotBlank(message = "FIELD_REQUIRED")
    String code;

    @NotBlank(message = "FIELD_REQUIRED")
    String name;

    String summary;
    String description;
    Integer durationDays;
    Integer durationNights;
    BigDecimal basePrice;
    Integer maxPeople;
    boolean isActive;
    boolean isFeatured;
    @Valid
    List<Destination> destinations;
}
