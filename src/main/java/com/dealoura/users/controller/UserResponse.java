package com.dealoura.users.controller;

import com.dealoura.users.domain.UserRole;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        UserRole role,
        Instant createdAt
) {
}
