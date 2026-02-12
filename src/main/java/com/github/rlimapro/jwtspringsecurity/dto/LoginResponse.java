package com.github.rlimapro.jwtspringsecurity.dto;

import lombok.Builder;

@Builder
public record LoginResponse(
    String accessToken,
    Long expiration
) { }
