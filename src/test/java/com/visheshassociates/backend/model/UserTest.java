package com.visheshassociates.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void gettersAndSettersWork() {
        User u = new User("alice", "alice@example.com", "pw", "ROLE_CLIENT");
        assertEquals("alice", u.getUsername());
        assertEquals("alice@example.com", u.getEmail());
        assertEquals("pw", u.getPassword());
        assertEquals("ROLE_CLIENT", u.getRoles());

        u.setId(42L);
        u.setUsername("bob");
        u.setEmail("bob@example.com");
        u.setPassword("secret");
        u.setRoles("ROLE_ADMIN");

        assertEquals(42L, u.getId());
        assertEquals("bob", u.getUsername());
        assertEquals("bob@example.com", u.getEmail());
        assertEquals("secret", u.getPassword());
        assertEquals("ROLE_ADMIN", u.getRoles());
    }
}
