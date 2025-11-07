package com.tech.webbuild.service;

import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.entity.User;
import org.springframework.http.ResponseEntity;

public interface UserService {
    User save(User user);
    ResponseEntity<ApiResponse<?>> listUsers();
}
