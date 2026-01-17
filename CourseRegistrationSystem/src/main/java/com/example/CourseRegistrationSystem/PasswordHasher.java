package com.example.CourseRegistrationSystem;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHasher {
    public static void main(String[] args){
        String encoded = new BCryptPasswordEncoder(12).encode("admin123");
        System.out.println(encoded);
    }
}
