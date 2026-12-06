package mindforge;

import java.util.List;

/** Immutable multiple-choice challenge. */
public final class Question {
    private final String prompt;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;

    public Question(String prompt, List<String> options, int correctIndex, String explanation) {
        if (prompt == null || prompt.isBlank() || options == null || options.size() != 4
                || correctIndex < 0 || correctIndex >= 4) {
            throw new IllegalArgumentException("Question needs text, four options, and a valid correct index.");
        }
        this.prompt = prompt;
        this.options = List.copyOf(options);
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }
    public String prompt() { return prompt; }
    public List<String> options() { return options; }
    public boolean isCorrect(int option) { return option == correctIndex; }
    public String explanation() { return explanation; }
}
