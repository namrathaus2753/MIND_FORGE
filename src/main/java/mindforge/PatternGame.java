package mindforge;
import java.util.List;

public final class PatternGame extends Game {
    public PatternGame() { super("Pattern Portal", Skill.PATTERN); }
    @Override public List<Question> questions() {
        return List.of(
            new Question("Complete the sequence: 2, 4, 8, 16, ?", List.of("24", "30", "32", "36"), 2, "Each number doubles, so the next is 32."),
            new Question("Complete the sequence: A, C, F, J, ?", List.of("O", "M", "N", "P"), 0, "Letter positions jump +2, +3, +4, then +5 to O."),
            new Question("Complete the sequence: 1, 4, 9, 16, ?", List.of("20", "24", "26", "25"), 3, "These are consecutive squares: 1², 2², 3², 4², 5²."),
            new Question("Complete the sequence: 3, 6, 11, 18, ?", List.of("25", "27", "28", "29"), 1, "The differences are 3, 5, 7 and then 9. So 18 + 9 = 27."),
            new Question("Complete the pattern: RED, BLUE, RED, BLUE, ?", List.of("RED", "GREEN", "YELLOW", "BLUE"), 0, "The two colours alternate, so RED is next.")
        );
    }
}
