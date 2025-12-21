package com.aigerim.admission.admissionplatform.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGen {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "Aa1234567&"; // ← сюда впиши новый пароль
        String encoded = encoder.encode(rawPassword);

        System.out.println(encoded);
    }
}
