package com.tech.webbuild.controller;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.dto.UpdateUser;
import com.tech.webbuild.service.UserServiceImpl;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserServiceImpl userService;


    //    @PostMapping("/save")
//    public ResponseEntity<String> saveuser(@RequestBody @Valid RegisterUserRequest requestUser) {
//        userService.saveUser(requestUser);
//        return ResponseEntity.ok("user create successfully");
//    }
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<?>> getUserList(@RequestBody @Valid PaginationDto paginationDto) {
        return userService.listUsers(paginationDto);
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<ApiResponse<?>> getUserById(@PathVariable Integer id) {
        return userService.listUserById(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<?>> deleteUserById(@PathVariable Integer id) {
        return userService.deleteUserById(id);
    }


    @PutMapping("/update")
    public ResponseEntity<ApiResponse<?>> updateById(@RequestBody @Valid UpdateUser updateUser) {
        return userService.updateUserById(updateUser);
    }
}



