package com.github.rlimapro.jwtspringsecurity.service;

import com.github.rlimapro.jwtspringsecurity.dto.LoginPayload;
import com.github.rlimapro.jwtspringsecurity.dto.LoginResponse;
import com.github.rlimapro.jwtspringsecurity.dto.RegisterUserPayload;
import com.github.rlimapro.jwtspringsecurity.dto.UserResponse;
import com.github.rlimapro.jwtspringsecurity.exception.EmailAlreadyExistsException;
import com.github.rlimapro.jwtspringsecurity.exception.InvalidCredentialsException;
import com.github.rlimapro.jwtspringsecurity.exception.UserDisabledException;
import com.github.rlimapro.jwtspringsecurity.model.Role;
import com.github.rlimapro.jwtspringsecurity.model.User;
import com.github.rlimapro.jwtspringsecurity.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserResponse createUser(RegisterUserPayload createPayload) {

        if(userRepository.existsByEmail(createPayload.email())) {
            throw new EmailAlreadyExistsException("Este email já está sendo utilizado.");
        }

        User user = User.builder()
            .fullName(createPayload.fullName())
            .email(createPayload.email())
            .password(passwordEncoder.encode(createPayload.password()))
            .enabled(true)
            .role(createPayload.role() != null ? createPayload.role() : Role.USER)
            .build();

        User savedUser = userRepository.save(user);

        return mapToUserResponse(savedUser);
    }
    
    public LoginResponse login(LoginPayload loginPayload) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginPayload.email(),
                    loginPayload.password()
                )
            );
        } catch (DisabledException e) {
            throw new UserDisabledException("Sua conta está desabilitada. Entre em contato com o suporte.");
        } catch (BadCredentialsException e) {
            throw new InvalidCredentialsException("E-mail ou senha incorretos. Por favor, tente novamente.");
        } catch (Exception e) {
            throw new InvalidCredentialsException("Erro ao realizar login. Tente novamente.");
        }

        User user = userRepository.findByEmail(loginPayload.email()).orElse(null);

        return mapToResponse(user);
    }

    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
            .id(user.getId())
            .fullName(user.getFullName())
            .email(user.getEmail())
            .enabled(user.getEnabled())
            .role(user.getRole())
            .createdAt(user.getCreatedAt())
            .build();
    }

    private LoginResponse mapToResponse(User user) {
        String accessToken = jwtService.generateToken(user);

        return LoginResponse.builder()
            .accessToken(accessToken)
            .expiration(jwtService.getExpirationTime())
            .build();
    }
}
