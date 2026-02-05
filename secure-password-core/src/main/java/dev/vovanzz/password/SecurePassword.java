package dev.vovanzz.password;

import dev.vovanzz.password.config.HashConfig;
import dev.vovanzz.password.generator.PasswordGenerator;
import dev.vovanzz.password.generator.PasswordGeneratorConfig;
import dev.vovanzz.password.hash.PasswordHasher;
import dev.vovanzz.password.strength.PasswordStrengthEvaluator;
import dev.vovanzz.password.strength.PasswordStrengthResult;

/**
 * Facade for all password operations.
 * Provides a simple API for password hashing, verification, generation, and strength evaluation.
 */
public class SecurePassword {
    private final PasswordHasher hasher;
    private final PasswordGenerator generator;
    private final PasswordStrengthEvaluator evaluator;

    /**
     * Creates a SecurePassword instance with default configuration.
     */
    public SecurePassword() {
        this(HashConfig.defaults());
    }

    /**
     * Creates a SecurePassword instance with custom hash configuration.
     */
    public SecurePassword(HashConfig hashConfig) {
        this.hasher = new PasswordHasher(hashConfig);
        this.generator = new PasswordGenerator();
        this.evaluator = new PasswordStrengthEvaluator();
    }

    // ===== Hashing Operations =====

    /**
     * Hashes a password using Argon2id.
     */
    public String hash(String password) {
        return hasher.hash(password);
    }

    /**
     * Verifies a password against its hash.
     */
    public boolean verify(String hash, String password) {
        return hasher.verify(hash, password);
    }

    /**
     * Checks if a hash needs to be regenerated.
     */
    public boolean needsRehash(String hash) {
        return hasher.needsRehash(hash);
    }

    // ===== Generation Operations =====

    /**
     * Generates a random password with default settings.
     */
    public String generate() {
        return generator.generate();
    }

    /**
     * Generates a random password with custom configuration.
     */
    public String generate(PasswordGeneratorConfig config) {
        return generator.generate(config);
    }

    /**
     * Generates a memorable passphrase.
     */
    public String generatePassphrase(int wordCount) {
        return generator.generatePassphrase(wordCount);
    }

    // ===== Strength Evaluation =====

    /**
     * Evaluates password strength.
     */
    public PasswordStrengthResult evaluate(String password) {
        return evaluator.evaluate(password);
    }

    /**
     * Quick check if password is strong enough.
     */
    public boolean isStrong(String password) {
        return evaluator.evaluate(password).isStrong();
    }

    /**
     * Releases resources. Call when done using this instance.
     */
    public void close() {
        hasher.close();
    }
}
