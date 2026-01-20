package com.example.travel_booking_backend.dto.response;

import com.example.travel_booking_backend.dto.request.destination_section.DestinationSectionCreateRequestDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DestinationResponseDto {

    Integer id;
    String code;
    String name;
    String title;
    String bannerUrl;
    String thumbnailUrl;
    String description;
    List<DestinationSectionResponseDto> sections;
}
