package dev.vovanzz.password.config;

/**
 * Configuration for Argon2 password hashing.
 */
public class HashConfig {
    private final int iterations;
    private final int memoryKB;
    private final int parallelism;

    private HashConfig(Builder builder) {
        this.iterations = builder.iterations;
        this.memoryKB = builder.memoryKB;
        this.parallelism = builder.parallelism;
    }

    public int getIterations() {
        return iterations;
    }

    public int getMemoryKB() {
        return memoryKB;
    }

    public int getParallelism() {
        return parallelism;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns OWASP recommended configuration.
     */
    public static HashConfig owasp() {
        return builder()
            .iterations(3)
            .memoryKB(47104) // 46 MB
            .parallelism(1)
            .build();
    }

    /**
     * Returns default configuration (balanced security/performance).
     */
    public static HashConfig defaults() {
        return builder().build();
    }

    public static class Builder {
        private int iterations = 2;
        private int memoryKB = 65536; // 64 MB
        private int parallelism = 1;

        public Builder iterations(int iterations) {
            if (iterations < 1) {
                throw new IllegalArgumentException("Iterations must be at least 1");
            }
            this.iterations = iterations;
            return this;
        }

        public Builder memoryKB(int memoryKB) {
            if (memoryKB < 1024) {
                throw new IllegalArgumentException("Memory must be at least 1024 KB");
            }
            this.memoryKB = memoryKB;
            return this;
        }

        public Builder parallelism(int parallelism) {
            if (parallelism < 1) {
                throw new IllegalArgumentException("Parallelism must be at least 1");
            }
            this.parallelism = parallelism;
            return this;
        }

        public HashConfig build() {
            return new HashConfig(this);
        }
    }
}
