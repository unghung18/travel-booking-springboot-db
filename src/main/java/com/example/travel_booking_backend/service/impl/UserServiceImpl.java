package com.example.travel_booking_backend.service.impl;

import com.example.travel_booking_backend.dto.request.user.UserUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.UserResponse;
import com.example.travel_booking_backend.entity.User;
import com.example.travel_booking_backend.exception.AppException;
import com.example.travel_booking_backend.enums.ErrorCode;
import com.example.travel_booking_backend.mapper.UserMapper;
import com.example.travel_booking_backend.repository.UserRepository;
import com.example.travel_booking_backend.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;
    UserMapper userMapper;

    public UserResponse getUserById(int id){
        User user = userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        return userMapper.toUserResponse(user);
    }

    public Page<UserResponse> getUserList(String search, Pageable pageable){
        Page<User> users;

        if (search == null || search.isBlank()) {
            users = userRepository.findAll(pageable);
        } else {
            users = userRepository.findByFullNameContaining(search, pageable);
        }

        return users.map(userMapper::toUserResponse);
    }
    public UserResponse updateUser( UserUpdateRequestDto request){
        User user = userRepository.findById(request.getId()).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        userMapper.updateUser(user, request);
        return userMapper.toUserResponse(user);
    }

    public void deleteUser(int id){
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
          throw new AppException(ErrorCode.USER_NOT_EXISTED);
        }
    }
}
