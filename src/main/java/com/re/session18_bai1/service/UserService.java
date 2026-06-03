package com.re.session18_bai1.service;

import com.re.session18_bai1.model.dto.request.LoginRequest;
import com.re.session18_bai1.model.dto.request.RegisterRequest;
import com.re.session18_bai1.model.dto.response.AuthResponse;

public interface UserService {
    void register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
