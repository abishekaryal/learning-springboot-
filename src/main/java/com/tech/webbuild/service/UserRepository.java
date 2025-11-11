package com.tech.webbuild.service;

import com.tech.webbuild.entity.User;
import org.springframework.data.repository.Repository;

interface UserRepository extends Repository<User, Integer> {
}
