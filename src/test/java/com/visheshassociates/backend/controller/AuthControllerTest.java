package com.visheshassociates.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mockito;
import static org.mockito.Mockito.when;
import org.springframework.http.ResponseEntity;

import com.visheshassociates.backend.model.User;
import com.visheshassociates.backend.service.UserService;

class AuthControllerTest {

    @Test
    void health_returnsOk() {
        AuthController c = new AuthController(Mockito.mock(UserService.class));
        ResponseEntity<String> r = c.health();
        assertEquals("vishesh-backend: OK", r.getBody());
    }

    @Test
    void register_returnsCreatedWithPasswordNull() {
        UserService us = Mockito.mock(UserService.class);
        AuthController c = new AuthController(us);

        User input = new User();
        input.setUsername("dave");
        input.setEmail("dave@example.com");
        input.setPassword("secret");

        User created = new User();
        created.setUsername("dave");
        created.setEmail("dave@example.com");
        created.setPassword("encoded");
        created.setRoles("ROLE_CLIENT");

        when(us.registerUser(any(User.class))).thenReturn(created);

        ResponseEntity<?> resp = c.register(input);
        assertTrue(resp.getBody() instanceof User);
        User returned = (User) resp.getBody();
        assertNull(returned.getPassword());
        assertEquals("dave", returned.getUsername());
    }
}
