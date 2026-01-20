package com.example.travel_booking_backend.entity;

import com.example.travel_booking_backend.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User extends BaseEntity{

    @Column(unique = true, nullable = false)
    String username;

    @Column(nullable = false)
    String password;

    String email;
    String fullName;

    @Enumerated(EnumType.STRING)
    Role role;
}
