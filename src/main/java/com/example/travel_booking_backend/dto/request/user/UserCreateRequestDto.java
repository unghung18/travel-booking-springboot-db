package com.example.travel_booking_backend.dto.request.user;

import com.example.travel_booking_backend.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateRequestDto {

    @NotNull(message = "FIELD_REQUIRED")
    String username;

    @NotNull
    String password;

    @Email(message = "INVALID_EMAIL")
    String email;

    String fullName;
    Role role = Role.CLIENT;
}
