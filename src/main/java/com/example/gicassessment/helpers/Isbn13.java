package com.example.gicassessment.helpers;

import java.security.SecureRandom;

public final class Isbn13 {
    private static final SecureRandom RAND = new SecureRandom();

    private Isbn13() {}

    public static String generate() {
        // Make first 12 digits (use 978 prefix + 9 random digits)
        StringBuilder base12 = new StringBuilder("978");
        for (int i = 0; i < 9; i++) {
            base12.append(RAND.nextInt(10));
        }

        int check = checkDigit(base12.toString());
        return base12.append(check).toString();
    }

    public static int checkDigit(String first12Digits) {
        if (first12Digits == null || first12Digits.length() != 12 || !first12Digits.matches("\\d{12}")) {
            throw new IllegalArgumentException("ISBN-13 base must be exactly 12 digits");
        }

        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = first12Digits.charAt(i) - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }

        return (10 - (sum % 10)) % 10;
    }
}
