package com.ecommerce.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class SkuGenerator {

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final int SKU_LENGTH = 8;

    private final Random random = new Random();

    public String generateSku() {
        StringBuilder sb = new StringBuilder(SKU_LENGTH);

        for (int i = 0; i < SKU_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }

        return "PRD-" + sb;
    }
}