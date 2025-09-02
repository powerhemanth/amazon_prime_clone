package com.amazon.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestBcrypt {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "rasool@123";
        String encodedPassword = "$2a$10$onMYRSsLdHhbaE5hi8lYHerNBHIn81Og1srLR7YsBNXejPI6uNncy";
        System.out.println("Encoded Password: " + encodedPassword);

        // Verify the password
        boolean matches = encoder.matches(rawPassword, encodedPassword);
        System.out.println("Password Matches: " + matches);
    }
}