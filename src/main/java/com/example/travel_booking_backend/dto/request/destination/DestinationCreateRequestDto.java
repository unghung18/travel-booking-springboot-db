package com.example.travel_booking_backend.dto.request.destination;

import com.example.travel_booking_backend.dto.request.destination_section.DestinationSectionCreateRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DestinationCreateRequestDto {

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

    @NotEmpty(message = "FIELD_REQUIRED")
    List<@Valid DestinationSectionCreateRequestDto> sections;
}
