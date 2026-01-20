package com.example.travel_booking_backend.exception;

import com.example.travel_booking_backend.dto.response.common.BaseResponseDto;
import com.example.travel_booking_backend.dto.response.common.ValidationErrorResponse;
import com.example.travel_booking_backend.enums.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<BaseResponseDto> handleAppException(AppException e) {
        ErrorCode errorCode = e.getErrorCode();
        BaseResponseDto baseResponseDto = new BaseResponseDto();

        baseResponseDto.setCode(errorCode.getCode());
        baseResponseDto.setMessage(errorCode.getMessage());
        return ResponseEntity.status(errorCode.getStatusCode()).body(baseResponseDto);
    }

    // Handle những error khi validation input
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ValidationErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ) {
        Map<String, List<String>> errorsMap = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String enumKey = error.getDefaultMessage(); // FIELD_REQUIRED
            ErrorCode errorCode = ErrorCode.valueOf(enumKey);

            errorsMap.computeIfAbsent(fieldName, k -> new ArrayList<>())
                    .add(errorCode.getMessage());
        });

        ValidationErrorResponse response = new ValidationErrorResponse();
        response.setCode(400); // Bad request
        response.setMessage("Thất bại");
        response.setErrors(errorsMap);

        return ResponseEntity.badRequest().body(response);
    }

    // Handle route không tồn tại
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<BaseResponseDto> handleNotFound(NoHandlerFoundException e) {
        BaseResponseDto response = new BaseResponseDto();
        response.setCode(404);
        response.setMessage("API not found: " + e.getRequestURL());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

}
