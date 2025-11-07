package com.tech.webbuild.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListUserResponse {
    private  String email;
    private String Username;
    private String FullName;
    private String Address;
    private String City;

}
