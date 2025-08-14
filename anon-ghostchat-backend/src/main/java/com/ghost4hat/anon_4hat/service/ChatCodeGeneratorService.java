package com.ghost4hat.anon_4hat.service;

import java.security.SecureRandom;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class ChatCodeGeneratorService {
    private static final String CHARS = "abcdefghijklmnopqrstuvwxyz0123456789";
    private static final int LENGTH = 6;

    public static String generateCode() {
        StringBuilder stringBuilder = new StringBuilder();
        Random random = new SecureRandom();

        for (int i = 0; i < LENGTH; i++) {
            stringBuilder.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }

        return stringBuilder.toString();
    } 
}
