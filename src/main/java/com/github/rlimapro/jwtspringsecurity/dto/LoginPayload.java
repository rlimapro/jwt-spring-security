package com.github.rlimapro.jwtspringsecurity.dto;

import lombok.Builder;

@Builder
public record LoginPayload(
    String email,
    String password
) { }
