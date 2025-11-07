package com.tech.webbuild.controller;

import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<?>> getUserList(){
        return userService.listUsers();
    }
}


