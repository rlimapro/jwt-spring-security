package com.github.rlimapro.jwtspringsecurity.dto;

import com.github.rlimapro.jwtspringsecurity.model.Role;
import lombok.Builder;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
public record UserResponse(
    UUID id,
    String fullName,
    String email,
    Role role,
    Boolean enabled,
    OffsetDateTime createdAt
) { }
