package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.auth.AuthLoginRequest;
import com.example.travel_booking_backend.dto.request.user.UserCreateRequestDto;
import com.example.travel_booking_backend.dto.response.AuthResponse;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.UserResponse;
import com.example.travel_booking_backend.service.impl.AuthServiceImpl;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController {

    AuthServiceImpl authService;

    @PostMapping("/login")
    BaseResponseDto<AuthResponse> login(@RequestBody AuthLoginRequest request){
        BaseResponseDto<AuthResponse> baseResponseDto = new BaseResponseDto<>();
        baseResponseDto.setData(authService.login(request));

        return baseResponseDto;
    }

    @PostMapping("/register")
    BaseResponseDto<UserResponse> register(@RequestBody UserCreateRequestDto request){
        BaseResponseDto<UserResponse> baseResponseDto = new BaseResponseDto<>();
        baseResponseDto.setData(authService.register(request));

        return baseResponseDto;
    }

}
