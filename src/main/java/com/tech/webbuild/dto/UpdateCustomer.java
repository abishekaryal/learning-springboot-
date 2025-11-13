package com.tech.webbuild.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomer {
    private Integer id;

    private String fullName;

    private String email;

    private String password;

    private String phoneNumber1;
}
