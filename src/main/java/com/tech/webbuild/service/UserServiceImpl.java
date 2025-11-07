package com.tech.webbuild.service;

import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.ListUserResponse;
import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.entity.User;
import com.tech.webbuild.exception.DuplicateEmailException;
import com.tech.webbuild.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service

public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepo  userRepo;
//    public User saveUser(RegisterUserRequest registerUserRequest){
//        User user = new User();
//        boolean existsByEmail=userRepo.existsByEmail(registerUserRequest.getEmail());
//        if(existsByEmail){
//            throw new DuplicateEmailException("email already exists");
//            }
//        boolean existsByUsername=userRepo.existsByUsername(registerUserRequest.getUsername());
//        if(existsByUsername){
//            throw new RuntimeException("username already exists");
//        }
//        boolean existsByPhone=userRepo.existsByPhone(registerUserRequest.getPhone());
//        if(existsByPhone){
//            throw new RuntimeException("phone already exists");
//
//        }
//        user.setFullName(registerUserRequest.getFullName());
//        user.setUsername(registerUserRequest.getUsername());
//        user.setPassword(registerUserRequest.getPassword());
//
//        user.setEmail(registerUserRequest.getEmail());
//        user.setPassword(registerUserRequest.getPassword());
//        return userRepo.save(user);
//
//    }

    @Override
    public User save(User user) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<?>> listUsers() {
        List<User> users = userRepo.findAll();
        List<ListUserResponse> listUserResponse = new ArrayList<>();
        for (User user : users) {
            ListUserResponse listUserDto = new ListUserResponse();
            listUserDto.setUsername(user.getUsername());
            listUserDto.setEmail(user.getEmail());
            listUserDto.setFullName(user.getFullName());

            listUserResponse.add(listUserDto);
        }
        ApiResponse<?> apiResponse = new ApiResponse(true,"user listed successful",200, LocalDateTime.now(),listUserResponse);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);

    }
}
