package com.github.rlimapro.jwtspringsecurity.dto;

import com.github.rlimapro.jwtspringsecurity.model.Role;
import lombok.Builder;

@Builder
public record RegisterUserPayload(
    String fullName,
    String email,
    String password,
    Role role
) { }
