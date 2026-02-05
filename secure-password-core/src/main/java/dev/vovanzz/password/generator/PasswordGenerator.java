package dev.vovanzz.password.generator;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generates cryptographically secure random passwords.
 */
public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()_+-=[]{}|;:,.<>?";

    private final SecureRandom random = new SecureRandom();

    /**
     * Generates a random password with default settings (16 characters, all character types).
     */
    public String generate() {
        return generate(PasswordGeneratorConfig.builder().build());
    }

    /**
     * Generates a random password with custom configuration.
     */
    public String generate(PasswordGeneratorConfig config) {
        StringBuilder charPool = new StringBuilder();
        List<Character> required = new ArrayList<>();

        if (config.isIncludeLowercase()) {
            charPool.append(LOWERCASE);
            required.add(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }

        if (config.isIncludeUppercase()) {
            charPool.append(UPPERCASE);
            required.add(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }

        if (config.isIncludeDigits()) {
            charPool.append(DIGITS);
            required.add(DIGITS.charAt(random.nextInt(DIGITS.length())));
        }

        if (config.isIncludeSpecial()) {
            charPool.append(SPECIAL);
            required.add(SPECIAL.charAt(random.nextInt(SPECIAL.length())));
        }

        if (charPool.length() == 0) {
            throw new IllegalArgumentException("At least one character type must be included");
        }

        String pool = charPool.toString();
        List<Character> password = new ArrayList<>(required);

        // Fill remaining length with random characters
        int remaining = config.getLength() - required.size();
        for (int i = 0; i < remaining; i++) {
            password.add(pool.charAt(random.nextInt(pool.length())));
        }

        // Shuffle to avoid predictable patterns
        Collections.shuffle(password, random);

        StringBuilder result = new StringBuilder();
        for (Character c : password) {
            result.append(c);
        }

        return result.toString();
    }

    /**
     * Generates a memorable passphrase (e.g., "correct-horse-battery-staple").
     */
    public String generatePassphrase(int wordCount) {
        if (wordCount < 3 || wordCount > 10) {
            throw new IllegalArgumentException("Word count must be between 3 and 10");
        }

        String[] words = {
            "correct", "horse", "battery", "staple", "dragon", "monkey",
            "elephant", "garden", "mountain", "river", "sunset", "thunder",
            "crystal", "shadow", "whisper", "phoenix", "ocean", "forest",
            "comet", "lightning", "meadow", "glacier", "volcano", "rainbow",
            "breeze", "aurora", "cascade", "horizon", "nebula", "quantum"
        };

        StringBuilder passphrase = new StringBuilder();
        for (int i = 0; i < wordCount; i++) {
            if (i > 0) passphrase.append("-");
            passphrase.append(words[random.nextInt(words.length)]);
        }

        return passphrase.toString();
    }
}
