package com.passwordgen;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()_-+=<>?/{}~|";

    private static final SecureRandom random = new SecureRandom();

    public static String generate(int length, boolean useUpper, boolean useLower, boolean useDigits, boolean useSymbols) {

        StringBuilder charset = new StringBuilder();
        List<Character> passwordChars = new ArrayList<>();

        // Must include at least one from each selected set
        if (useUpper) {
            charset.append(UPPER);
            passwordChars.add(UPPER.charAt(random.nextInt(UPPER.length())));
        }
        if (useLower) {
            charset.append(LOWER);
            passwordChars.add(LOWER.charAt(random.nextInt(LOWER.length())));
        }
        if (useDigits) {
            charset.append(DIGITS);
            passwordChars.add(DIGITS.charAt(random.nextInt(DIGITS.length())));
        }
        if (useSymbols) {
            charset.append(SYMBOLS);
            passwordChars.add(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
        }

        if (charset.length() == 0)
            throw new IllegalArgumentException("Select at least one character set!");

        // Fill remaining length
        while (passwordChars.size() < length) {
            int index = random.nextInt(charset.length());
            passwordChars.add(charset.charAt(index));
        }

        // Shuffle for randomness
        Collections.shuffle(passwordChars, random);

        // Convert list to string
        StringBuilder password = new StringBuilder();
        for (char c : passwordChars)
            password.append(c);

        return password.toString();
    }

    // Strength Meter
    public static String getStrength(int length, boolean u, boolean l, boolean d, boolean s) {

        int charsetSize = 0;
        if (u) charsetSize += UPPER.length();
        if (l) charsetSize += LOWER.length();
        if (d) charsetSize += DIGITS.length();
        if (s) charsetSize += SYMBOLS.length();

        double entropy = length * (Math.log(charsetSize) / Math.log(2));

        if (entropy < 40) return "Weak";
        else if (entropy < 60) return "Medium";
        else if (entropy < 80) return "Strong";
        else return "Very Strong";
    }
}