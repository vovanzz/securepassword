package dev.vovanzz.password.api.controller;

import dev.vovanzz.password.SecurePassword;
import dev.vovanzz.password.api.dto.*;
import dev.vovanzz.password.generator.PasswordGeneratorConfig;
import dev.vovanzz.password.strength.PasswordStrengthResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * REST API for password operations.
 */
@RestController
@RequestMapping("/api/v1/password")
public class PasswordController {

    private final SecurePassword securePassword;

    public PasswordController(SecurePassword securePassword) {
        this.securePassword = securePassword;
    }

    @PostMapping("/hash")
    public ResponseEntity<HashResponse> hashPassword(@Valid @RequestBody HashRequest request) {
        String hash = securePassword.hash(request.getPassword());
        return ResponseEntity.ok(new HashResponse(hash));
    }

    @PostMapping("/verify")
    public ResponseEntity<VerifyResponse> verifyPassword(@Valid @RequestBody VerifyRequest request) {
        boolean matches = securePassword.verify(request.getHash(), request.getPassword());
        return ResponseEntity.ok(new VerifyResponse(matches));
    }

    @PostMapping("/generate")
    public ResponseEntity<GenerateResponse> generatePassword(@RequestBody(required = false) GenerateRequest request) {
        String password;

        if (request == null) {
            password = securePassword.generate();
        } else {
            PasswordGeneratorConfig config = PasswordGeneratorConfig.builder()
                .length(request.getLength() != null ? request.getLength() : 16)
                .includeLowercase(request.isIncludeLowercase())
                .includeUppercase(request.isIncludeUppercase())
                .includeDigits(request.isIncludeDigits())
                .includeSpecial(request.isIncludeSpecial())
                .build();
            password = securePassword.generate(config);
        }

        return ResponseEntity.ok(new GenerateResponse(password));
    }

    @GetMapping("/generate/passphrase")
    public ResponseEntity<GenerateResponse> generatePassphrase(
            @RequestParam(defaultValue = "4") int wordCount) {

        String passphrase = securePassword.generatePassphrase(wordCount);
        return ResponseEntity.ok(new GenerateResponse(passphrase));
    }

    @PostMapping("/evaluate")
    public ResponseEntity<EvaluateResponse> evaluatePassword(@Valid @RequestBody EvaluateRequest request) {
        PasswordStrengthResult result = securePassword.evaluate(request.getPassword());

        return ResponseEntity.ok(new EvaluateResponse(
            result.getStrength().name(),
            result.getScore(),
            result.getEntropy(),
            result.getWarnings(),
            result.getSuggestions()
        ));
    }
}
