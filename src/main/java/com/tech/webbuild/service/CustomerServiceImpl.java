package com.tech.webbuild.service;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.*;
import com.tech.webbuild.entity.Customer;
import com.tech.webbuild.entity.User;
import com.tech.webbuild.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepo customerRepo;

    public ResponseEntity<ApiResponse<?>> saveCustomer(RegisterCustomerRequest registerCustomerRequest) {
        Customer customer = new Customer();
        customer.setFullName(registerCustomerRequest.getFullName());
        customer.setPhoneNumber(registerCustomerRequest.getPhoneNumber());
        customer.setEmail(registerCustomerRequest.getEmail());
        customer.setPassword(registerCustomerRequest.getPassword());
        customerRepo.save(customer);
        ApiResponse<?> apiResponse = new ApiResponse(true,"Customer created successful",200, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
    @Override
    public ResponseEntity<ApiResponse<?>> listCustomer(PaginationDto paginationDto) {
        Pageable pageable = PageRequest.of(paginationDto.getPage(), paginationDto.getSize());
        Page<Customer> customers;
        if (paginationDto.getKeyword() != null && !paginationDto.getKeyword().trim().isEmpty()) {
            customers = customerRepo.searchCustomer(paginationDto.getKeyword().trim(), pageable);
        } else {
            customers = customerRepo.findAll(pageable);
        }
        List<ListCustomerResponse> listCustomerResponse = new ArrayList<>();
        for (Customer customer : customers) {
            ListCustomerResponse listCustomerDto = new ListCustomerResponse();
            listCustomerDto.setCustomerEmail(customer.getEmail());
            listCustomerDto.setCustomerName(customer.getFullName());

            listCustomerResponse.add(listCustomerDto);
        }
        ApiResponse<?> apiResponse = new ApiResponse(true,"customer listed successful",200, LocalDateTime.now(),listCustomerResponse);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @Override
    public ResponseEntity<ApiResponse<?>> listCustomerById(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<?>> deleteCustomerById(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<?>> updateCustomerById(UpdateCustomer updateCustomer) {
        return null;
    }
}