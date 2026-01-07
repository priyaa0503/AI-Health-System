package com.health.ai.health_ai_system.service;

import com.health.ai.health_ai_system.dto.AuthResponse;
import com.health.ai.health_ai_system.dto.LoginRequest;
import com.health.ai.health_ai_system.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
