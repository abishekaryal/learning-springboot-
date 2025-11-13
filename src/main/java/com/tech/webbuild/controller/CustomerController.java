package com.tech.webbuild.controller;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.*;
import com.tech.webbuild.service.CustomerService;
import com.tech.webbuild.service.CustomerServiceImpl;
import com.tech.webbuild.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
@Autowired
private CustomerService customerService;
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<?>> savecustomer(@RequestBody @Valid RegisterCustomerRequest requestCustomer) {
        return customerService.saveCustomer(requestCustomer);
    }
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<?>> getCustomerList(@RequestBody @Valid PaginationDto paginationDto) {
        return customerService.listCustomer(paginationDto);
    }
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<ApiResponse<?>> deleteCustomerById(@PathVariable Integer id) {
//        return customerService.deleteCustomerById(id);
//    }
//    @PutMapping("/update/{id}")
//    public ResponseEntity<ApiResponse<?>> updateById(@RequestBody @Valid UpdateCustomer updateCustomer, @PathVariable Integer id) {
//        return customerService.updateCustomerById(updateCustomer);
//    }
}
