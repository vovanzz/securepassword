package dev.vovanzz.password.generator;

/**
 * Configuration for password generation.
 */
public class PasswordGeneratorConfig {
    private final int length;
    private final boolean includeLowercase;
    private final boolean includeUppercase;
    private final boolean includeDigits;
    private final boolean includeSpecial;

    private PasswordGeneratorConfig(Builder builder) {
        this.length = builder.length;
        this.includeLowercase = builder.includeLowercase;
        this.includeUppercase = builder.includeUppercase;
        this.includeDigits = builder.includeDigits;
        this.includeSpecial = builder.includeSpecial;
    }

    public int getLength() {
        return length;
    }

    public boolean isIncludeLowercase() {
        return includeLowercase;
    }

    public boolean isIncludeUppercase() {
        return includeUppercase;
    }

    public boolean isIncludeDigits() {
        return includeDigits;
    }

    public boolean isIncludeSpecial() {
        return includeSpecial;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int length = 16;
        private boolean includeLowercase = true;
        private boolean includeUppercase = true;
        private boolean includeDigits = true;
        private boolean includeSpecial = true;

        public Builder length(int length) {
            if (length < 8 || length > 128) {
                throw new IllegalArgumentException("Length must be between 8 and 128");
            }
            this.length = length;
            return this;
        }

        public Builder includeLowercase(boolean include) {
            this.includeLowercase = include;
            return this;
        }

        public Builder includeUppercase(boolean include) {
            this.includeUppercase = include;
            return this;
        }

        public Builder includeDigits(boolean include) {
            this.includeDigits = include;
            return this;
        }

        public Builder includeSpecial(boolean include) {
            this.includeSpecial = include;
            return this;
        }

        public PasswordGeneratorConfig build() {
            return new PasswordGeneratorConfig(this);
        }
    }
}
