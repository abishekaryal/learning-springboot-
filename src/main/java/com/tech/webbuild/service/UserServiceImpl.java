package com.tech.webbuild.service;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.ListUserResponse;
import com.tech.webbuild.dto.RegisterUserRequest;
import com.tech.webbuild.dto.UpdateUser;
import com.tech.webbuild.entity.User;
import com.tech.webbuild.exception.DuplicateEmailException;
import com.tech.webbuild.repo.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service

public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);





    @Autowired
    private UserRepo  userRepo;
    @Autowired
    private UserRepo userRepository;
    public User saveUser(RegisterUserRequest registerUserRequest){
        User user = new User();
        boolean existsByEmail=userRepo.existsByEmail(registerUserRequest.getEmail());
        if(existsByEmail){
            log.error("fail to save user due to email already exists",registerUserRequest
                    .getEmail());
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

    @Override
    public User save(User user) {
        return null;
    }

    @Override
    public ResponseEntity<ApiResponse<?>> listUsers(PaginationDto paginationDto) {
        Pageable pageable = PageRequest.of(paginationDto.getPage(), paginationDto.getSize());
        Page<User> users;
        if (paginationDto.getKeyword()!=null && !paginationDto.getKeyword().trim().isEmpty()){
             users=userRepo.searchUsers(paginationDto.getKeyword().trim(),pageable);
        }
        else {
            users=userRepo.findAll(pageable);
        }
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
    @Override
    public ResponseEntity<ApiResponse<?>> listUserById(Integer id) {
        Optional<User> user = userRepo.findById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("User with id " + id + " not found");
        }

        ApiResponse<?> response = new ApiResponse<>(true, "User is fetch successfully",200, LocalDateTime.now(), user.get());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<ApiResponse<?>> updateUserById(UpdateUser updateUser) {
        Optional<User> user = userRepo.findById(updateUser.getId());
        User userToUpdate = user.get();
        userToUpdate.setUsername(updateUser.getUsername());
        userToUpdate.setPassword(updateUser.getPassword());

        userToUpdate.setFullName(updateUser.getFullName());
        userToUpdate.setEmail(updateUser.getEmail());

        userRepo.save(userToUpdate);

        ApiResponse<?> response = new ApiResponse<>(true, "User update successfully",200, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    public ResponseEntity<ApiResponse<?>> deleteUserById(Integer id) {
        Optional<User> userOpt = userRepo.findById(id);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User with id " + id + " not found");
        }
        User user = userOpt.get();
        user.setDeleted(true);
        userRepo.save(user);
        ApiResponse<?> response = new ApiResponse<>(true, "User deleted successfully",200, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
