package com.tech.webbuild.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListCustomerResponse {
    private String customerId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
}
