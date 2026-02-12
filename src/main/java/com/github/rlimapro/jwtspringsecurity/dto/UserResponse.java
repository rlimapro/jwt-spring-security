package com.github.rlimapro.jwtspringsecurity.dto;

import lombok.Builder;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
public record UserResponse(
    UUID id,
    String fullName,
    String email,
    Boolean enabled,
    OffsetDateTime createdAt
) { }
