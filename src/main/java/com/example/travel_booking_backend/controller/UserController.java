package com.example.travel_booking_backend.controller;

import com.example.travel_booking_backend.dto.request.user.UserUpdateRequestDto;
import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.PageResponse;
import com.example.travel_booking_backend.dto.response.UserResponse;
import com.example.travel_booking_backend.service.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")

//Tự động tạo constructor với các field final hoặc @NonNull (và bỏ qua các field khác).
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {

    UserServiceImpl userService;

    @Operation(summary = "Xem chi tiết user")
    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    BaseResponseDto<UserResponse> getUserById(@RequestParam int id){
        BaseResponseDto<UserResponse> baseResponseDto = new BaseResponseDto<>();
        baseResponseDto.setData(userService.getUserById(id));
        return baseResponseDto;
    }

    @Operation(summary = "Lấy danh sách user")
    @GetMapping("/list")
    @PreAuthorize("hasRole('ADMIN')")
    PageResponse<UserResponse> getUserList(
            @RequestParam(required = false) String search,
            @ParameterObject Pageable pageable
    ){
        Page<UserResponse> page = userService.getUserList(search, pageable);

        PageResponse<UserResponse> pageResponse = PageResponse.<UserResponse>builder()
                .code(1000)
                .message("Thành công")
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();

        return pageResponse;
}

    @Operation(summary = "Chỉnh sửa user")
    @PutMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    BaseResponseDto<UserResponse> updateUser(@RequestBody UserUpdateRequestDto request){
        BaseResponseDto<UserResponse> baseResponseDto = new BaseResponseDto<>();

        userService.updateUser(request);

        UserResponse userResponse = new UserResponse();
        userResponse.setId(request.getId());

        baseResponseDto.setData(userResponse);
        return baseResponseDto;
    }

    @Operation(summary = "xóa user")
    @DeleteMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    BaseResponseDto<Void> deleteUser(@RequestParam int id) {
        BaseResponseDto<Void> baseResponseDto = new BaseResponseDto<>();
        userService.deleteUser(id);
        return baseResponseDto;
    }
}
