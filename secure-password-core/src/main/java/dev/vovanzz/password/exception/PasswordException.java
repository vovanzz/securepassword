package dev.vovanzz.password.exception;

/**
 * Base exception for password-related errors.
 */
public class PasswordException extends RuntimeException {

    public PasswordException(String message) {
        super(message);
    }

    public PasswordException(String message, Throwable cause) {
        super(message, cause);
    }
}
