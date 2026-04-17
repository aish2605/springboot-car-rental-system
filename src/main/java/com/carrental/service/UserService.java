package com.carrental.service;

import com.carrental.dto.LoginRequestDTO;
import com.carrental.dto.LoginResponseDTO;
import com.carrental.entity.User;

public interface UserService {

    User register(User user);

    LoginResponseDTO login(LoginRequestDTO request);
    long getTotalUsers();
}


