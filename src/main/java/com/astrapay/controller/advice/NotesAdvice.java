package com.astrapay.controller.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.astrapay.dto.BaseResponse;

@ControllerAdvice
class ExampleAdvice {
    @ResponseStatus(HttpStatus.CONFLICT) // 409
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Object>> handleConflict() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));
    }
}