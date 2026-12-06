package mindforge;
import java.util.List;

public final class AptitudeGame extends Game {
    public AptitudeGame() { super("Aptitude Arcade", Skill.APTITUDE); }
    @Override public List<Question> questions() {
        return List.of(
            new Question("A jacket costs Rs. 250. What is 20% of the price?", List.of("Rs. 40", "Rs. 50", "Rs. 60", "Rs. 75"), 1, "20% of 250 is (20/100) × 250 = 50."),
            new Question("A train covers 60 km each hour. Time needed for 150 km?", List.of("2 hours", "3 hours", "1.5 hours", "2.5 hours"), 3, "Time = distance / speed = 150/60 = 2.5 hours."),
            new Question("Two friends share Rs. 25 in the ratio 2:3. What is the smaller share?", List.of("Rs. 10", "Rs. 12", "Rs. 15", "Rs. 5"), 0, "Total parts = 5, so the smaller share is 2/5 × 25 = 10."),
            new Question("An item bought for Rs. 500 is sold for Rs. 600. Profit percentage?", List.of("10%", "15%", "20%", "25%"), 2, "Profit = 100, and (100/500) × 100 = 20%."),
            new Question("A Rs. 400 item has a 15% discount. What is the sale price?", List.of("Rs. 360", "Rs. 340", "Rs. 300", "Rs. 385"), 1, "15% of 400 is 60; sale price is Rs. 340.")
        );
    }
}
