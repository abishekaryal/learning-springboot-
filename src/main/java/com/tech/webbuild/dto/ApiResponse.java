package com.tech.webbuild.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tech.webbuild.exception.DuplicateEmailException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ApiResponse <T>{
    private Boolean success;
    private String message;
    private Integer statusCode;
    @JsonFormat(pattern = "yyyy-MM-dd:hh:mm:s a")
    private LocalDateTime timestamp;
    private T data;

    public ApiResponse(Boolean success, String message, Integer statusCode, LocalDateTime timestamp) {
        this.success = success;
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }
}


