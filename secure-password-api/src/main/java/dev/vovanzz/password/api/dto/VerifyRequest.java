package dev.vovanzz.password.api.dto;

import javax.validation.constraints.NotBlank;

public class VerifyRequest {
    @NotBlank
    private String hash;
    @NotBlank
    private String password;

    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
