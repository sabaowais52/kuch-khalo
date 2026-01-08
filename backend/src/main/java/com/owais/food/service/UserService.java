package com.owais.food.service;

import com.owais.food.dto.request.RegisterRequest;
import com.owais.food.entity.User;

import com.owais.food.dto.request.LoginRequest;
import com.owais.food.dto.response.LoginResponse;

public interface UserService {
    User register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
