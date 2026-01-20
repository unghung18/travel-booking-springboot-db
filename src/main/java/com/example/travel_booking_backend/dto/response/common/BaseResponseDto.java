package com.example.travel_booking_backend.dto.response.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponseDto<T> {
    int code;
    String message;
    T data;

    public static <T> BaseResponseDto<T> success(T data) {
        return new BaseResponseDto<>(1000, "Thành công", data);
    }

}
