package dev.vovanzz.password.api.dto;

public class HashResponse {
    private final String hash;

    public HashResponse(String hash) { this.hash = hash; }
    public String getHash() { return hash; }
}
