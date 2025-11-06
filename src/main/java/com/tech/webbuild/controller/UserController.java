package com.tech.webbuild.controller;

import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.entity.User;
import com.tech.webbuild.repo.UserRepo;
import com.tech.webbuild.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;


    @PostMapping("/save")
    public ResponseEntity<String> saveuser(@RequestBody @Valid RegisterUserRequest requestUser){
        userService.saveUser(requestUser);
                return ResponseEntity.ok("user create successfully");
        }
    }

