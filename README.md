# SecurePassword

A modern Java library for secure password operations using Argon2id hashing, password strength evaluation, and cryptographically secure random generation.

[![Java](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2%2B-green.svg)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

## Features

- ✅ **Argon2id Hashing** - Winner of the Password Hashing Competition, recommended by OWASP
- ✅ **Password Strength Evaluation** - Entropy calculation, pattern detection, common password checks
- ✅ **Secure Password Generation** - Cryptographically secure random passwords and passphrases
- ✅ **Spring Boot Starter** - Seamless integration with Spring Boot applications
- ✅ **REST API Demo** - Ready-to-use password management microservice
- ✅ **Memory Safe** - Clears sensitive data from memory after use

## Why SecurePassword?

Most applications still use outdated password hashing algorithms like MD5, SHA-1, or even plain bcrypt. **SecurePassword** provides:

- **Modern Security**: Argon2id is memory-hard, making brute-force attacks extremely expensive
- **Easy Integration**: One-line password hashing and verification
- **Best Practices**: OWASP-recommended configurations out of the box
- **Developer Friendly**: Comprehensive strength evaluation with actionable feedback

## Quick Start

### Maven Dependency

Add to your `pom.xml`:

```xml
<!-- Core Library -->
<dependency>
    <groupId>dev.vovanzz</groupId>
    <artifactId>secure-password-core</artifactId>
    <version>1.0.0</version>
</dependency>

<!-- Or Spring Boot Starter -->
<dependency>
    <groupId>dev.vovanzz</groupId>
    <artifactId>secure-password-spring</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Basic Usage (Java)

```java
import dev.vovanzz.password.SecurePassword;

public class Example {
    public static void main(String[] args) {
        SecurePassword sp = new SecurePassword();

        // Hash a password
        String hash = sp.hash("MySecurePassword123!");
        System.out.println("Hash: " + hash);

        // Verify password
        boolean matches = sp.verify(hash, "MySecurePassword123!");
        System.out.println("Matches: " + matches);

        // Generate a secure password
        String newPassword = sp.generate();
        System.out.println("Generated: " + newPassword);

        // Evaluate password strength
        var result = sp.evaluate("password123");
        System.out.println("Strength: " + result.getStrength());
        System.out.println("Score: " + result.getScore() + "/100");
        System.out.println("Warnings: " + result.getWarnings());

        sp.close();
    }
}
```

### Spring Boot Integration

#### 1. Configuration (application.yml)

```yaml
secure-password:
  argon2:
    iterations: 2
    memory-kb: 65536  # 64 MB
    parallelism: 1
```

#### 2. Inject and Use

```java
@Service
public class UserService {

    @Autowired
    private SecurePassword securePassword;

    public void registerUser(String username, String password) {
        // Evaluate strength before accepting
        var strength = securePassword.evaluate(password);
        if (!strength.isStrong()) {
            throw new WeakPasswordException(strength.getSuggestions());
        }

        // Hash and store
        String hash = securePassword.hash(password);
        userRepository.save(new User(username, hash));
    }

    public boolean loginUser(String username, String password) {
        User user = userRepository.findByUsername(username);
        return securePassword.verify(user.getPasswordHash(), password);
    }
}
```

## REST API

Run the demo API server:

```bash
cd secure-password-api
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Endpoints

#### Hash a Password

```bash
curl -X POST http://localhost:8080/api/v1/password/hash \
  -H "Content-Type: application/json" \
  -d '{"password": "MySecurePassword123!"}'
```

Response:
```json
{
  "hash": "$argon2id$v=19$m=65536,t=2,p=1$..."
}
```

#### Verify a Password

```bash
curl -X POST http://localhost:8080/api/v1/password/verify \
  -H "Content-Type: application/json" \
  -d '{
    "hash": "$argon2id$v=19$m=65536,t=2,p=1$...",
    "password": "MySecurePassword123!"
  }'
```

Response:
```json
{
  "matches": true
}
```

#### Generate a Password

```bash
curl -X POST http://localhost:8080/api/v1/password/generate \
  -H "Content-Type: application/json" \
  -d '{
    "length": 20,
    "includeSpecial": true
  }'
```

Response:
```json
{
  "password": "Kj9#mLp2$Xz5!Qw8@Rt4"
}
```

#### Generate a Passphrase

```bash
curl "http://localhost:8080/api/v1/password/generate/passphrase?wordCount=4"
```

Response:
```json
{
  "password": "correct-horse-battery-staple"
}
```

#### Evaluate Password Strength

```bash
curl -X POST http://localhost:8080/api/v1/password/evaluate \
  -H "Content-Type: application/json" \
  -d '{"password": "password123"}'
```

Response:
```json
{
  "strength": "WEAK",
  "score": 35,
  "entropy": 42.5,
  "warnings": [
    "This is a commonly used password",
    "Contains sequential characters"
  ],
  "suggestions": [
    "Avoid common passwords like 'password' or '123456'",
    "Mix uppercase, lowercase, numbers, and special characters"
  ]
}
```

## Architecture

```
┌─────────────────────────────────────┐
│       SecurePassword Facade         │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   PasswordHasher              │ │
│  │   (Argon2id)                  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   PasswordGenerator           │ │
│  │   (SecureRandom)              │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   PasswordStrengthEvaluator   │ │
│  │   (Entropy + Pattern Analysis)│ │
│  └───────────────────────────────┘ │
└─────────────────────────────────────┘
```

## Advanced Usage

### Custom Argon2 Configuration

```java
// OWASP recommended settings
HashConfig config = HashConfig.owasp();
SecurePassword sp = new SecurePassword(config);

// Custom settings
HashConfig custom = HashConfig.builder()
    .iterations(3)
    .memoryKB(47104)  // 46 MB
    .parallelism(1)
    .build();
```

### Custom Password Generation

```java
PasswordGeneratorConfig config = PasswordGeneratorConfig.builder()
    .length(24)
    .includeLowercase(true)
    .includeUppercase(true)
    .includeDigits(true)
    .includeSpecial(false)  // No special characters
    .build();

String password = generator.generate(config);
```

### Password Strength Evaluation

```java
PasswordStrengthResult result = evaluator.evaluate("MyP@ssw0rd!");

System.out.println("Strength: " + result.getStrength());
System.out.println("Entropy: " + result.getEntropy() + " bits");
System.out.println("Score: " + result.getScore() + "/100");

if (!result.isStrong()) {
    result.getSuggestions().forEach(System.out::println);
}
```

## Security Best Practices

### ✅ DO

- Use the default or OWASP configurations
- Evaluate password strength before accepting user passwords
- Clear sensitive data from memory using `close()`
- Use `needsRehash()` to detect outdated hashes and upgrade them

### ❌ DON'T

- Don't reduce Argon2 memory/iteration parameters below defaults
- Don't log or expose password hashes
- Don't use generated passwords as-is for systems requiring specific format
- Don't reuse a `SecurePassword` instance across threads without synchronization

## Project Structure

```
secure-password-parent/
├── secure-password-core/           # Core library
│   ├── hash/                       # Argon2 password hashing
│   ├── generator/                  # Secure password generation
│   ├── strength/                   # Strength evaluation
│   ├── config/                     # Configuration classes
│   └── exception/                  # Custom exceptions
├── secure-password-spring/         # Spring Boot starter
│   └── spring/                     # Auto-configuration
└── secure-password-api/            # REST API demo
    ├── controller/                 # REST controllers
    └── dto/                        # Data transfer objects
```

## Configuration Reference

### Argon2 Parameters

| Parameter | Default | OWASP | Description |
|-----------|---------|-------|-------------|
| `iterations` | 2 | 3 | Time cost (number of passes) |
| `memoryKB` | 65536 (64 MB) | 47104 (46 MB) | Memory cost |
| `parallelism` | 1 | 1 | Number of threads |

## Why Argon2?

- **Winner of PHC**: Password Hashing Competition (2015)
- **Memory-Hard**: Resistant to GPU/ASIC attacks
- **Recommended by OWASP**: Industry standard for password storage
- **Configurable**: Tune memory/time cost based on your threat model
- **Side-Channel Resistant**: Constant-time verification

## Performance

Typical hashing time with default settings on modern hardware:
- **Hash**: ~200-300ms
- **Verify**: ~200-300ms
- **Generate**: <1ms
- **Evaluate**: <1ms

*Note: Hashing is intentionally slow to resist brute-force attacks*

## Testing

Run all tests:

```bash
mvn test
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

Created by Vladimir Zalkind as a volunteer project to promote better password security practices.

## Acknowledgments

- Argon2 reference implementation by Alex Biryukov, Daniel Dinu, and Dmitry Khovratovich
- OWASP Password Storage Cheat Sheet
- NIST Digital Identity Guidelines (SP 800-63B)

## Links

- [GitHub Repository](https://github.com/vovanzz/securepassword)
- [Argon2 Specification](https://github.com/P-H-C/phc-winner-argon2)
- [OWASP Password Storage](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html)

---

⭐ If this library helps you build more secure applications, please consider giving it a star on GitHub!
