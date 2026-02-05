package dev.vovanzz.password.strength;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Evaluates password strength based on entropy, patterns, and best practices.
 */
public class PasswordStrengthEvaluator {
    private static final Logger log = LoggerFactory.getLogger(PasswordStrengthEvaluator.class);

    private static final Pattern LOWERCASE = Pattern.compile("[a-z]");
    private static final Pattern UPPERCASE = Pattern.compile("[A-Z]");
    private static final Pattern DIGITS = Pattern.compile("[0-9]");
    private static final Pattern SPECIAL = Pattern.compile("[^a-zA-Z0-9]");
    private static final Pattern SEQUENTIAL = Pattern.compile("(abc|bcd|cde|def|efg|fgh|ghi|hij|ijk|jkl|klm|lmn|mno|nop|opq|pqr|qrs|rst|stu|tuv|uvw|vwx|wxy|xyz|012|123|234|345|456|567|678|789)", Pattern.CASE_INSENSITIVE);
    private static final Pattern REPEATED = Pattern.compile("(.)\\1{2,}");

    // Common weak passwords
    private static final Set<String> COMMON_PASSWORDS = Set.of(
        "password", "123456", "12345678", "qwerty", "abc123", "monkey",
        "1234567", "letmein", "trustno1", "dragon", "baseball", "iloveyou",
        "master", "sunshine", "ashley", "bailey", "passw0rd", "shadow",
        "123123", "654321", "superman", "qazwsx", "michael", "football"
    );

    /**
     * Evaluates password strength.
     */
    public PasswordStrengthResult evaluate(String password) {
        if (password == null || password.isEmpty()) {
            return PasswordStrengthResult.builder()
                .strength(PasswordStrength.VERY_WEAK)
                .entropy(0)
                .score(0)
                .addWarning("Password is empty")
                .addSuggestion("Create a password with at least 12 characters")
                .build();
        }

        PasswordStrengthResult.Builder resultBuilder = PasswordStrengthResult.builder();

        // Calculate entropy
        double entropy = calculateEntropy(password);
        resultBuilder.entropy(entropy);

        // Determine strength from entropy
        PasswordStrength strength = PasswordStrength.fromEntropy(entropy);
        resultBuilder.strength(strength);

        // Calculate score (0-100)
        int score = calculateScore(password, entropy);
        resultBuilder.score(score);

        // Add warnings and suggestions
        addFeedback(password, resultBuilder);

        return resultBuilder.build();
    }

    /**
     * Calculates Shannon entropy of the password.
     */
    private double calculateEntropy(String password) {
        int poolSize = 0;

        if (LOWERCASE.matcher(password).find()) poolSize += 26;
        if (UPPERCASE.matcher(password).find()) poolSize += 26;
        if (DIGITS.matcher(password).find()) poolSize += 10;
        if (SPECIAL.matcher(password).find()) poolSize += 32;

        if (poolSize == 0) return 0;

        return password.length() * (Math.log(poolSize) / Math.log(2));
    }

    private int calculateScore(String password, double entropy) {
        int score = 0;

        // Length bonus
        score += Math.min(30, password.length() * 2);

        // Character variety bonus
        int variety = 0;
        if (LOWERCASE.matcher(password).find()) variety++;
        if (UPPERCASE.matcher(password).find()) variety++;
        if (DIGITS.matcher(password).find()) variety++;
        if (SPECIAL.matcher(password).find()) variety++;
        score += variety * 10;

        // Entropy bonus
        score += Math.min(40, (int)(entropy / 3));

        // Penalties
        if (COMMON_PASSWORDS.contains(password.toLowerCase())) score -= 50;
        if (SEQUENTIAL.matcher(password).find()) score -= 20;
        if (REPEATED.matcher(password).find()) score -= 15;

        return Math.max(0, Math.min(100, score));
    }

    private void addFeedback(String password, PasswordStrengthResult.Builder builder) {
        // Length checks
        if (password.length() < 8) {
            builder.addWarning("Password is too short (less than 8 characters)");
            builder.addSuggestion("Use at least 12 characters for better security");
        } else if (password.length() < 12) {
            builder.addSuggestion("Consider using at least 12 characters");
        }

        // Character variety
        int variety = 0;
        if (LOWERCASE.matcher(password).find()) variety++;
        if (UPPERCASE.matcher(password).find()) variety++;
        if (DIGITS.matcher(password).find()) variety++;
        if (SPECIAL.matcher(password).find()) variety++;

        if (variety < 3) {
            builder.addWarning("Password uses limited character types");
            builder.addSuggestion("Mix uppercase, lowercase, numbers, and special characters");
        }

        // Pattern checks
        if (COMMON_PASSWORDS.contains(password.toLowerCase())) {
            builder.addWarning("This is a commonly used password");
            builder.addSuggestion("Avoid common passwords like 'password' or '123456'");
        }

        if (SEQUENTIAL.matcher(password).find()) {
            builder.addWarning("Contains sequential characters");
            builder.addSuggestion("Avoid sequences like 'abc' or '123'");
        }

        if (REPEATED.matcher(password).find()) {
            builder.addWarning("Contains repeated characters");
            builder.addSuggestion("Avoid repeating characters like 'aaa' or '111'");
        }
    }
}
