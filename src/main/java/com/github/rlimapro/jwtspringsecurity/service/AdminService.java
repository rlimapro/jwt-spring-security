package com.github.rlimapro.jwtspringsecurity.service;

import com.github.rlimapro.jwtspringsecurity.exception.UserNotFoundException;
import com.github.rlimapro.jwtspringsecurity.model.User;
import com.github.rlimapro.jwtspringsecurity.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;

    public void deactivateUser(UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com id: " + userId));

        user.setEnabled(false);
        userRepository.save(user);
    }
}
