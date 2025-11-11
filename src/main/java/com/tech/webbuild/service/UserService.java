package com.tech.webbuild.service;

import com.tech.webbuild.core.dto.PaginationDto;
import com.tech.webbuild.dto.ApiResponse;
import com.tech.webbuild.dto.UpdateUser;
import com.tech.webbuild.entity.User;
import org.springframework.http.ResponseEntity;

import java.awt.print.Pageable;
import java.time.LocalDate;

public interface UserService {
    User save(User user);
    ResponseEntity<ApiResponse<?>> listUsers (PaginationDto paginationDto);
   ResponseEntity<ApiResponse<?>> listUserById (Integer id);
   ResponseEntity<ApiResponse<?>> deleteUserById (Integer id);
   ResponseEntity<ApiResponse<?>> updateUserById (UpdateUser updateUser);

}
