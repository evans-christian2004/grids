package com.grids.common;

import com.grids.user.exception.UserExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserExistsException.class)
    public ResponseEntity<?> handleUserExistsException(UserExistsException e){
        ErrorResponse userExists = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "User already exists");
        return new ResponseEntity<>(userExists, HttpStatus.CONFLICT);
    }
}
