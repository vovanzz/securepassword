package dev.vovanzz.password.strength;

import java.util.ArrayList;
import java.util.List;

/**
 * Results of password strength evaluation.
 */
public class PasswordStrengthResult {
    private final PasswordStrength strength;
    private final double entropy;
    private final int score; // 0-100
    private final List<String> warnings;
    private final List<String> suggestions;

    private PasswordStrengthResult(Builder builder) {
        this.strength = builder.strength;
        this.entropy = builder.entropy;
        this.score = builder.score;
        this.warnings = new ArrayList<>(builder.warnings);
        this.suggestions = new ArrayList<>(builder.suggestions);
    }

    public PasswordStrength getStrength() {
        return strength;
    }

    public double getEntropy() {
        return entropy;
    }

    public int getScore() {
        return score;
    }

    public List<String> getWarnings() {
        return new ArrayList<>(warnings);
    }

    public List<String> getSuggestions() {
        return new ArrayList<>(suggestions);
    }

    public boolean isStrong() {
        return strength == PasswordStrength.STRONG || strength == PasswordStrength.VERY_STRONG;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private PasswordStrength strength;
        private double entropy;
        private int score;
        private List<String> warnings = new ArrayList<>();
        private List<String> suggestions = new ArrayList<>();

        public Builder strength(PasswordStrength strength) {
            this.strength = strength;
            return this;
        }

        public Builder entropy(double entropy) {
            this.entropy = entropy;
            return this;
        }

        public Builder score(int score) {
            this.score = Math.max(0, Math.min(100, score));
            return this;
        }

        public Builder addWarning(String warning) {
            this.warnings.add(warning);
            return this;
        }

        public Builder addSuggestion(String suggestion) {
            this.suggestions.add(suggestion);
            return this;
        }

        public PasswordStrengthResult build() {
            return new PasswordStrengthResult(this);
        }
    }
}
