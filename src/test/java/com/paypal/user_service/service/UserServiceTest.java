package com.paypal.user_service.service;

import com.paypal.user_service.dto.RegisterRequest;
import com.paypal.user_service.dto.UserResponse;
import com.paypal.user_service.exception.DuplicateEmailException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void shouldRegisterUserSuccessfully() {
        UserResponse response = userService.register(new RegisterRequest("Alice", "alice@example.com", "secret123"));

        assertThat(response.getEmail()).isEqualTo("alice@example.com");
        assertThat(response.getName()).isEqualTo("Alice");
    }

    @Test
    void shouldRejectDuplicateEmail() {
        userService.register(new RegisterRequest("Bob", "bob@example.com", "secret123"));

        assertThrows(DuplicateEmailException.class, () ->
                userService.register(new RegisterRequest("Bobby", "bob@example.com", "secret123"))
        );
    }
}
