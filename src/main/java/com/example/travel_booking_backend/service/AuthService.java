package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.auth.AuthLoginRequest;
import com.example.travel_booking_backend.dto.request.user.UserCreateRequestDto;
import com.example.travel_booking_backend.dto.response.AuthResponse;
import com.example.travel_booking_backend.dto.response.UserResponse;

public interface AuthService {
    UserResponse register(UserCreateRequestDto request);
    AuthResponse login(AuthLoginRequest request);
}
