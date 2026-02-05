package dev.vovanzz.password.api.dto;

public class GenerateResponse {
    private final String password;

    public GenerateResponse(String password) { this.password = password; }
    public String getPassword() { return password; }
}
