package com.dealoura.users.service;

import com.dealoura.users.domain.User;
import com.dealoura.users.controller.UserRequest;
import com.dealoura.users.controller.UserResponse;
import com.dealoura.users.repository.UserRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Profile("!nodb")
public class UserService {

    private final UserRepository userRepository;

    public UserResponse create(UserRequest request) {
        User user = new User();
        user.setEmail(request.email());
        user.setRole(request.role());
        return toResponse(userRepository.save(user));
    }

    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse findById(UUID id) {
        return toResponse(getOrThrow(id));
    }

    public UserResponse update(UUID id, UserRequest request) {
        User user = getOrThrow(id);
        user.setEmail(request.email());
        user.setRole(request.role());
        return toResponse(userRepository.save(user));
    }

    public void delete(UUID id) {
        User user = getOrThrow(id);
        userRepository.delete(user);
    }

    private User getOrThrow(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getRole(), user.getCreatedAt());
    }
}
