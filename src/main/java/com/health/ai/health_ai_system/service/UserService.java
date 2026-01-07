package com.health.ai.health_ai_system.service;

import com.health.ai.health_ai_system.model.User;

public interface UserService {

    User getUserByEmail(String email);

    User register(User user);
}
