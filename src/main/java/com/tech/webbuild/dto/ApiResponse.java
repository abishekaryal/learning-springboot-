package com.tech.webbuild.dto;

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

public class ApiResponse {
    private Boolean success;
    private String message;
    private Integer statusCode;
    private LocalDateTime timestamp;


}
