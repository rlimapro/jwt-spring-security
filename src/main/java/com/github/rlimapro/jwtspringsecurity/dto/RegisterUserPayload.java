package com.github.rlimapro.jwtspringsecurity.dto;

import lombok.Builder;

@Builder
public record RegisterUserPayload(
    String fullName,
    String email,
    String password
) { }
