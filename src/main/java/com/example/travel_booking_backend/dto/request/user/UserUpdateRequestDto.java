package com.example.travel_booking_backend.dto.request.user;

import com.example.travel_booking_backend.enums.Role;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequestDto {

    Integer id;
    String fullName;
    Role role = Role.CLIENT;
}
