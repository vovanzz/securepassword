package dev.vovanzz.password;

import dev.vovanzz.password.generator.PasswordGeneratorConfig;
import dev.vovanzz.password.strength.PasswordStrength;
import dev.vovanzz.password.strength.PasswordStrengthResult;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SecurePasswordTest {

    private SecurePassword securePassword;

    @BeforeEach
    void setUp() {
        securePassword = new SecurePassword();
    }

    @AfterEach
    void tearDown() {
        securePassword.close();
    }

    @Test
    void testHashAndVerify() {
        String password = "MySecurePassword123!";
        String hash = securePassword.hash(password);

        assertNotNull(hash);
        assertTrue(hash.startsWith("$argon2id$"));
        assertTrue(securePassword.verify(hash, password));
        assertFalse(securePassword.verify(hash, "WrongPassword"));
    }

    @Test
    void testGeneratePassword() {
        String password = securePassword.generate();

        assertNotNull(password);
        assertEquals(16, password.length());

        // Verify it's strong
        assertTrue(securePassword.isStrong(password));
    }

    @Test
    void testGenerateCustomPassword() {
        PasswordGeneratorConfig config = PasswordGeneratorConfig.builder()
            .length(20)
            .includeSpecial(false)
            .build();

        String password = securePassword.generate(config);

        assertNotNull(password);
        assertEquals(20, password.length());
        assertFalse(password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{}|;:,.<>?].*"));
    }

    @Test
    void testGeneratePassphrase() {
        String passphrase = securePassword.generatePassphrase(4);

        assertNotNull(passphrase);
        assertTrue(passphrase.contains("-"));
        assertEquals(3, passphrase.split("-").length - 1 + 1); // Count word separators + 1
    }

    @Test
    void testEvaluateWeakPassword() {
        PasswordStrengthResult result = securePassword.evaluate("123456");

        assertEquals(PasswordStrength.VERY_WEAK, result.getStrength());
        assertFalse(result.isStrong());
        assertTrue(result.getWarnings().size() > 0);
    }

    @Test
    void testEvaluateStrongPassword() {
        PasswordStrengthResult result = securePassword.evaluate("Tr0ub4dor&3Xtr@Strong!");

        assertTrue(result.getStrength() == PasswordStrength.STRONG ||
                  result.getStrength() == PasswordStrength.VERY_STRONG);
        assertTrue(result.isStrong());
        assertTrue(result.getScore() > 70);
    }

    @Test
    void testNeedsRehash() {
        String hash = securePassword.hash("password123");
        assertFalse(securePassword.needsRehash(hash));

        // Old format should need rehash
        assertTrue(securePassword.needsRehash("$2a$10$oldBcryptHash"));
    }
}
