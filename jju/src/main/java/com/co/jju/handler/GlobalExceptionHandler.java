package com.co.jju.handler;

import com.co.jju.exception.DuplicateUserInfoCheckException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateUserInfoCheckException.class)
    public ResponseEntity<?> handleDuplicateUserId(DuplicateUserInfoCheckException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.getMessage()); // "이미 사용 중인 아이디입니다."
    }
}

