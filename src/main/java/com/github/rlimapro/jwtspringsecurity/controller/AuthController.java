package com.github.rlimapro.jwtspringsecurity.controller;

import com.github.rlimapro.jwtspringsecurity.dto.LoginPayload;
import com.github.rlimapro.jwtspringsecurity.dto.LoginResponse;
import com.github.rlimapro.jwtspringsecurity.dto.RegisterUserPayload;
import com.github.rlimapro.jwtspringsecurity.dto.UserResponse;
import com.github.rlimapro.jwtspringsecurity.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterUserPayload payload) {
        return ResponseEntity.ok().body(authService.createUser(payload));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginPayload payload) {
        return ResponseEntity.ok().body(authService.login(payload));
    }
}
