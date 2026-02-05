package dev.vovanzz.password.spring;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for SecurePassword.
 */
@ConfigurationProperties(prefix = "secure-password")
public class SecurePasswordProperties {

    private Argon2 argon2 = new Argon2();

    public Argon2 getArgon2() {
        return argon2;
    }

    public void setArgon2(Argon2 argon2) {
        this.argon2 = argon2;
    }

    public static class Argon2 {
        /**
         * Number of iterations (time cost).
         */
        private int iterations = 2;

        /**
         * Memory cost in KB.
         */
        private int memoryKB = 65536; // 64 MB

        /**
         * Parallelism factor.
         */
        private int parallelism = 1;

        public int getIterations() {
            return iterations;
        }

        public void setIterations(int iterations) {
            this.iterations = iterations;
        }

        public int getMemoryKB() {
            return memoryKB;
        }

        public void setMemoryKB(int memoryKB) {
            this.memoryKB = memoryKB;
        }

        public int getParallelism() {
            return parallelism;
        }

        public void setParallelism(int parallelism) {
            this.parallelism = parallelism;
        }
    }
}
