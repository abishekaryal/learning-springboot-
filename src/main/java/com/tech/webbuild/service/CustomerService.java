package com.tech.webbuild.service;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.RegisterCustomerRequest;
import com.tech.webbuild.dto.UpdateCustomer;
import com.tech.webbuild.dto.UpdateUser;
import com.tech.webbuild.entity.Customer;
import com.tech.webbuild.entity.User;
import org.springframework.http.ResponseEntity;

public interface CustomerService {
    ResponseEntity<ApiResponse<?>> saveCustomer(RegisterCustomerRequest registerCustomerRequest);
    ResponseEntity<ApiResponse<?>> listCustomer (PaginationDto paginationDto);
    ResponseEntity<ApiResponse<?>> listCustomerById (Integer id);
    ResponseEntity<ApiResponse<?>> deleteCustomerById (Integer id);
    ResponseEntity<ApiResponse<?>> updateCustomerById (UpdateCustomer updateCustomer);
}
