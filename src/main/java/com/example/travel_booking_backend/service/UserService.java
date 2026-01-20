package com.example.travel_booking_backend.service;

import com.example.travel_booking_backend.dto.request.user.UserUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponse getUserById(int id);
    Page<UserResponse> getUserList(String search, Pageable pageable);
    UserResponse updateUser( UserUpdateRequestDto request);
    void deleteUser(int id);
}
