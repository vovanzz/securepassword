package dev.vovanzz.password.api.dto;

public class VerifyResponse {
    private final boolean matches;

    public VerifyResponse(boolean matches) { this.matches = matches; }
    public boolean isMatches() { return matches; }
}
