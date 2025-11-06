package com.tech.webbuild.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@ToString
public class RegisterUserRequest {
    @NotBlank (message= "name not be null")
    private String username;

    private String password;
    @Email(message = "valid email")
    private String email;
    @NotBlank(message = "name cant be null")
    private String fullName;

    @Size(min=10,max=10, message="num should be 10")
    private String phone;
    @Past(message="must be in past")
    private LocalDate DOB;

}
