package com.tech.webbuild.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class UpdateUser {
    @NotBlank(message = "name not be null")
    private String username;

    private String password;
    @Email(message = "valid email")
    private String email;
    @NotBlank(message = "name cant be null")
    private String fullName;

    @Size(min = 10, max = 10, message = "num should be 10")
    private String phone;
    @Past(message = "must be in past")
    private LocalDate DOB;


    private Integer id;
    private Boolean isdeleted=false;

}

   
