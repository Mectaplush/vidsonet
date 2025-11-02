package com.vidsonet_backend.service;

import com.vidsonet_backend.dto.user.LoginRequest;
import com.vidsonet_backend.dto.user.RegisterRequest;
import com.vidsonet_backend.dto.user.AuthResponse;
import org.springframework.transaction.annotation.Transactional;

public interface AuthService {
    @Transactional
    void register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(String refreshToken);
}
