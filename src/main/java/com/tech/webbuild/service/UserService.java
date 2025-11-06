package com.tech.webbuild.service;

import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.entity.User;
import com.tech.webbuild.exception.DuplicateEmailException;
import com.tech.webbuild.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service

public class UserService {
    @Autowired
    private UserRepo  userRepo;

    public User saveUser(RegisterUserRequest registerUserRequest){
        User user = new User();
        boolean existsByEmail=userRepo.existsByEmail(registerUserRequest.getEmail());
        if(existsByEmail){
            throw new DuplicateEmailException("email already exists");
            }
        boolean existsByUsername=userRepo.existsByUsername(registerUserRequest.getUsername());
        if(existsByUsername){
            throw new RuntimeException("username already exists");
        }
        boolean existsByPhone=userRepo.existsByPhone(registerUserRequest.getPhone());
        if(existsByPhone){
            throw new RuntimeException("phone already exists");

        }
        user.setFullName(registerUserRequest.getFullName());
        user.setUsername(registerUserRequest.getUsername());
        user.setPassword(registerUserRequest.getPassword());

        user.setEmail(registerUserRequest.getEmail());
        user.setPassword(registerUserRequest.getPassword());
        return userRepo.save(user);

    }
}
