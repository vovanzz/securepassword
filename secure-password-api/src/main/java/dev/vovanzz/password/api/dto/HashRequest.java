package dev.vovanzz.password.api.dto;

import javax.validation.constraints.NotBlank;

public class HashRequest {
    @NotBlank(message = "Password is required")
    private String password;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
