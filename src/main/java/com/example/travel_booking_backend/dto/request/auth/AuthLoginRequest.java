package com.example.travel_booking_backend.dto.request.auth;


import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthLoginRequest {

    @NotNull(message = "FIELD_REQUIRED")
    String username;
    @NotNull(message = "FIELD_REQUIRED")
    String password;


}
