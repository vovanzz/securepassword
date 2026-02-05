package dev.vovanzz.password.api.dto;

import java.util.List;

public class EvaluateResponse {
    private final String strength;
    private final int score;
    private final double entropy;
    private final List<String> warnings;
    private final List<String> suggestions;

    public EvaluateResponse(String strength, int score, double entropy, List<String> warnings, List<String> suggestions) {
        this.strength = strength;
        this.score = score;
        this.entropy = entropy;
        this.warnings = warnings;
        this.suggestions = suggestions;
    }

    public String getStrength() { return strength; }
    public int getScore() { return score; }
    public double getEntropy() { return entropy; }
    public List<String> getWarnings() { return warnings; }
    public List<String> getSuggestions() { return suggestions; }
}
