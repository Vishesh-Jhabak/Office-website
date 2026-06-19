package com.visheshassociates.backend.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

class SecurityConfigTest {

    @Test
    void passwordEncoderProducesAndVerifiesHash() {
        SecurityConfig cfg = new SecurityConfig();
        PasswordEncoder encoder = cfg.passwordEncoder();
        assertNotNull(encoder);
        String raw = "s3cr3t";
        String encoded = encoder.encode(raw);
        assertNotNull(encoded);
        assertTrue(encoder.matches(raw, encoded));
    }
}
