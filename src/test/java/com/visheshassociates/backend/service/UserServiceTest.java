package com.visheshassociates.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.visheshassociates.backend.model.User;
import com.visheshassociates.backend.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void registerUser_usernameExists_throws() {
        User u = new User();
        u.setUsername("alice");
        when(userRepository.existsByUsername("alice")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> userService.registerUser(u));
        assertEquals("Username already taken", ex.getMessage());
    }

    @Test
    void registerUser_emailExists_throws() {
        User u = new User();
        u.setUsername("bob");
        u.setEmail("bob@example.com");
        when(userRepository.existsByUsername("bob")).thenReturn(false);
        when(userRepository.existsByEmail("bob@example.com")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> userService.registerUser(u));
        assertEquals("Email already in use", ex.getMessage());
    }

    @Test
    void registerUser_success_encodes_setsRole_and_saves() {
        User u = new User();
        u.setUsername("carol");
        u.setEmail("carol@example.com");
        u.setPassword("plainpass");
        u.setRoles(null);

        when(userRepository.existsByUsername("carol")).thenReturn(false);
        when(userRepository.existsByEmail("carol@example.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = userService.registerUser(u);

        assertNotNull(saved.getPassword());
        assertNotEquals("plainpass", saved.getPassword());
        assertEquals("ROLE_CLIENT", saved.getRoles());
        verify(userRepository).save(any(User.class));
    }
}
