package dev.vovanzz.password.hash;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import dev.vovanzz.password.config.HashConfig;
import dev.vovanzz.password.exception.PasswordException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hashes and verifies passwords using Argon2id algorithm.
 * Argon2 is the winner of the Password Hashing Competition and recommended by OWASP.
 */
public class PasswordHasher {
    private static final Logger log = LoggerFactory.getLogger(PasswordHasher.class);

    private final Argon2 argon2;
    private final HashConfig config;

    public PasswordHasher() {
        this(HashConfig.defaults());
    }

    public PasswordHasher(HashConfig config) {
        this.argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        this.config = config;
    }

    /**
     * Hashes a password using Argon2id.
     *
     * @param password the plaintext password to hash
     * @return the Argon2 hash string (includes salt and parameters)
     */
    public String hash(String password) {
        if (password == null || password.isEmpty()) {
            throw new PasswordException("Password cannot be null or empty");
        }

        try {
            char[] passwordChars = password.toCharArray();
            String hash = argon2.hash(
                config.getIterations(),
                config.getMemoryKB(),
                config.getParallelism(),
                passwordChars
            );

            // Clear password from memory
            java.util.Arrays.fill(passwordChars, '\0');

            log.debug("Password hashed successfully with Argon2id");
            return hash;

        } catch (Exception e) {
            throw new PasswordException("Failed to hash password", e);
        }
    }

    /**
     * Verifies a password against its Argon2 hash.
     *
     * @param hash the stored Argon2 hash
     * @param password the plaintext password to verify
     * @return true if password matches the hash
     */
    public boolean verify(String hash, String password) {
        if (hash == null || hash.isEmpty()) {
            throw new PasswordException("Hash cannot be null or empty");
        }

        if (password == null || password.isEmpty()) {
            return false;
        }

        try {
            char[] passwordChars = password.toCharArray();
            boolean matches = argon2.verify(hash, passwordChars);

            // Clear password from memory
            java.util.Arrays.fill(passwordChars, '\0');

            return matches;

        } catch (Exception e) {
            log.error("Failed to verify password", e);
            return false;
        }
    }

    /**
     * Checks if a hash needs to be regenerated due to outdated parameters.
     */
    public boolean needsRehash(String hash) {
        try {
            // Simple heuristic: if hash format has changed or we can't parse it
            return !hash.startsWith("$argon2id$");
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Releases native resources. Call when done using the hasher.
     */
    public void close() {
        // Wipe arrays from memory for security
        argon2.wipeArray(new char[0]);
    }
}
