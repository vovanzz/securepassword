package dev.vovanzz.password.strength;

/**
 * Represents the strength level of a password.
 */
public enum PasswordStrength {
    /**
     * Very weak password (< 28 bits of entropy).
     * Easily crackable, not recommended.
     */
    VERY_WEAK(0, 28, "Very Weak - Easily crackable"),

    /**
     * Weak password (28-35 bits of entropy).
     * Vulnerable to attacks, should be avoided.
     */
    WEAK(28, 35, "Weak - Vulnerable to attacks"),

    /**
     * Fair password (36-59 bits of entropy).
     * Acceptable but could be stronger.
     */
    FAIR(36, 59, "Fair - Acceptable but could be stronger"),

    /**
     * Strong password (60-127 bits of entropy).
     * Good security for most applications.
     */
    STRONG(60, 127, "Strong - Good security"),

    /**
     * Very strong password (>= 128 bits of entropy).
     * Excellent security, highly resistant to attacks.
     */
    VERY_STRONG(128, Double.MAX_VALUE, "Very Strong - Excellent security");

    private final double minEntropy;
    private final double maxEntropy;
    private final String description;

    PasswordStrength(double minEntropy, double maxEntropy, String description) {
        this.minEntropy = minEntropy;
        this.maxEntropy = maxEntropy;
        this.description = description;
    }

    public double getMinEntropy() {
        return minEntropy;
    }

    public double getMaxEntropy() {
        return maxEntropy;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines strength level based on entropy bits.
     */
    public static PasswordStrength fromEntropy(double entropy) {
        for (PasswordStrength strength : values()) {
            if (entropy >= strength.minEntropy && entropy < strength.maxEntropy) {
                return strength;
            }
        }
        return VERY_STRONG;
    }
}
