package com.campus.eventhub.dto.auth;

import com.campus.eventhub.model.enums.Role;

public record AuthResponse(
        String token,
        String userId,
        String name,
        String email,
        Role role
) {}
