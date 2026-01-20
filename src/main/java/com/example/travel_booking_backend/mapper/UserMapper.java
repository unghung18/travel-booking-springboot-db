package com.example.travel_booking_backend.mapper;


import com.example.travel_booking_backend.dto.request.user.UserCreateRequestDto;
import com.example.travel_booking_backend.dto.request.user.UserUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.UserResponse;
import com.example.travel_booking_backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequestDto request);
    UserResponse toUserResponse(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequestDto request);
}
