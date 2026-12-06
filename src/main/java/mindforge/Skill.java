package mindforge;

public enum Skill {
    LOGIC("Logical Reasoning"),
    APTITUDE("Quantitative Aptitude"),
    PATTERN("Pattern Recognition");

    private final String label;
    Skill(String label) { this.label = label; }
    public String label() { return label; }
}
