package dev.vovanzz.password.spring;

import dev.vovanzz.password.SecurePassword;
import dev.vovanzz.password.config.HashConfig;
import dev.vovanzz.password.generator.PasswordGenerator;
import dev.vovanzz.password.hash.PasswordHasher;
import dev.vovanzz.password.strength.PasswordStrengthEvaluator;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Boot auto-configuration for SecurePassword.
 */
@Configuration
@EnableConfigurationProperties(SecurePasswordProperties.class)
public class SecurePasswordAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public HashConfig hashConfig(SecurePasswordProperties properties) {
        return HashConfig.builder()
            .iterations(properties.getArgon2().getIterations())
            .memoryKB(properties.getArgon2().getMemoryKB())
            .parallelism(properties.getArgon2().getParallelism())
            .build();
    }

    @Bean
    @ConditionalOnMissingBean
    public PasswordHasher passwordHasher(HashConfig hashConfig) {
        return new PasswordHasher(hashConfig);
    }

    @Bean
    @ConditionalOnMissingBean
    public PasswordGenerator passwordGenerator() {
        return new PasswordGenerator();
    }

    @Bean
    @ConditionalOnMissingBean
    public PasswordStrengthEvaluator passwordStrengthEvaluator() {
        return new PasswordStrengthEvaluator();
    }

    @Bean
    @ConditionalOnMissingBean
    public SecurePassword securePassword(HashConfig hashConfig) {
        return new SecurePassword(hashConfig);
    }
}
