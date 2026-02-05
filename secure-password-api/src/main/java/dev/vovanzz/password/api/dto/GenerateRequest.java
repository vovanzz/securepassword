package dev.vovanzz.password.api.dto;

public class GenerateRequest {
    private Integer length = 16;
    private boolean includeLowercase = true;
    private boolean includeUppercase = true;
    private boolean includeDigits = true;
    private boolean includeSpecial = true;

    public Integer getLength() { return length; }
    public void setLength(Integer length) { this.length = length; }
    public boolean isIncludeLowercase() { return includeLowercase; }
    public void setIncludeLowercase(boolean includeLowercase) { this.includeLowercase = includeLowercase; }
    public boolean isIncludeUppercase() { return includeUppercase; }
    public void setIncludeUppercase(boolean includeUppercase) { this.includeUppercase = includeUppercase; }
    public boolean isIncludeDigits() { return includeDigits; }
    public void setIncludeDigits(boolean includeDigits) { this.includeDigits = includeDigits; }
    public boolean isIncludeSpecial() { return includeSpecial; }
    public void setIncludeSpecial(boolean includeSpecial) { this.includeSpecial = includeSpecial; }
}
