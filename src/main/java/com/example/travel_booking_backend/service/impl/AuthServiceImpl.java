package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.auth.AuthLoginRequest;
import com.example.travel_booking_backend.dto.request.user.UserCreateRequestDto;
import com.example.travel_booking_backend.dto.response.AuthResponse;
import com.example.travel_booking_backend.dto.response.UserResponse;
import com.example.travel_booking_backend.entity.User;
import com.example.travel_booking_backend.enums.Role;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.mapper.UserMapper;
import com.example.travel_booking_backend.repository.UserRepository;
import com.example.travel_booking_backend.security.JwtTokenProvider;
import com.example.travel_booking_backend.service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthServiceImpl implements AuthService {
    UserRepository userRepository;
    UserMapper userMapper;
    JwtTokenProvider tokenProvider;
    AuthenticationManager authenticationManager;
    PasswordEncoder passwordEncoder;

    @NonFinal
    @Value("${jwt.accessKey}")
    protected String ACCESS_KEY;

    @NonFinal
    @Value("${jwt.refreshKey}")
    protected String REFRESH_KEY;


    public AuthResponse login(AuthLoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        } catch (BadCredentialsException ex) {
            throw new AppException(ErrorCode.INVALID_LOGIN);
        } catch (Exception ex) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }


        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new AppException(ErrorCode.USER_EXISTED));


        String accessToken = tokenProvider.generateToken(user.getUsername(), user.getId(), ACCESS_KEY);
        String refreshToken = tokenProvider.generateToken(user.getUsername(), user.getId(), REFRESH_KEY);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setAccessToken(accessToken);
        authResponse.setRefreshToken(refreshToken);

        return authResponse;
    }

    ;

    public UserResponse register(UserCreateRequestDto request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        User user = userMapper.toUser(request);
        user.setRole(request.getRole() != null ? request.getRole() : Role.CLIENT);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        return userMapper.toUserResponse(userRepository.save(user));
    }
}
