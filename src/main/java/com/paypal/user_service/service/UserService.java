package com.paypal.user_service.service;

import com.paypal.user_service.dto.RegisterRequest;
import com.paypal.user_service.dto.UserResponse;
import com.paypal.user_service.entity.UserEntity;
import com.paypal.user_service.exception.DuplicateEmailException;
import com.paypal.user_service.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("User already exists with email: " + request.getEmail());
        }

        UserEntity saved = userRepository.save(new UserEntity(request.getName(), request.getEmail(), request.getPassword()));
        return new UserResponse(saved.getId(), saved.getName(), saved.getEmail());
    }

    public UserResponse getUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id));
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
