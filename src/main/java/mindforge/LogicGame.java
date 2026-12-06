package mindforge;
import java.util.List;

public final class LogicGame extends Game {
    public LogicGame() { super("Logic Detective", Skill.LOGIC); }
    @Override public List<Question> questions() {
        return List.of(
            new Question("All sensors are devices. All devices need power. What follows?", List.of("All sensors need power", "No sensors need power", "Some devices are not sensors", "Every device is a sensor"), 0, "Since every sensor is a device and all devices need power, sensors need power."),
            new Question("Robot A stands before B. Robot C stands after B. What is the order?", List.of("C, B, A", "A, B, C", "B, A, C", "A, C, B"), 1, "A is before B, and C is after B, giving A → B → C."),
            new Question("A secret number is even, greater than 7 and less than 10. What is it?", List.of("7", "9", "8", "10"), 2, "The only even integer strictly between 7 and 10 is 8."),
            new Question("Ava is taller than Ben, and Ben is taller than Cia. Who is tallest?", List.of("Cia", "Ben", "Cannot tell", "Ava"), 3, "Ava > Ben > Cia, so Ava is tallest."),
            new Question("If yesterday was Monday, what day is tomorrow?", List.of("Tuesday", "Wednesday", "Thursday", "Sunday"), 1, "Today is Tuesday, which makes tomorrow Wednesday.")
        );
    }
}
