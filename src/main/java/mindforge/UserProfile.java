package mindforge;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

/** User's local progress. No passwords or cloud accounts. */
public final class UserProfile {
    private final String username;
    private int xp;
    private int streak;
    private LocalDate lastPlayed;
    private final Map<Skill, Integer> attempts = new EnumMap<>(Skill.class);
    private final Map<Skill, Integer> correct = new EnumMap<>(Skill.class);

    public UserProfile(String username) {
        if (username == null || !username.matches("[a-zA-Z0-9_]{3,20}")) {
            throw new IllegalArgumentException("Use 3–20 letters, digits or underscores.");
        }
        this.username = username;
        for (Skill skill : Skill.values()) { attempts.put(skill, 0); correct.put(skill, 0); }
    }
    public String username() { return username; }
    public int xp() { return xp; }
    public int streak() { return streak; }
    public int attempts(Skill skill) { return attempts.get(skill); }
    public int correct(Skill skill) { return correct.get(skill); }
    public int accuracy(Skill skill) {
        int total = attempts(skill);
        return total == 0 ? 0 : Math.round(100f * correct(skill) / total);
    }
    public void recordRound(Skill skill, int score, int total) {
        if (score < 0 || total < 0 || score > total) throw new IllegalArgumentException("Invalid result");
        attempts.merge(skill, total, Integer::sum);
        correct.merge(skill, score, Integer::sum);
        xp += score * 100;
        LocalDate today = LocalDate.now();
        if (!today.equals(lastPlayed)) {
            streak = lastPlayed != null && lastPlayed.plusDays(1).equals(today) ? streak + 1 : 1;
            lastPlayed = today;
        }
    }
    // Package-private restore for ProfileStore; normal game code must use recordRound.
    void restore(int xp, int streak, LocalDate lastPlayed, Map<Skill,Integer> a, Map<Skill,Integer> c) {
        this.xp = Math.max(0, xp);
        this.streak = Math.max(0, streak);
        this.lastPlayed = lastPlayed;
        for (Skill skill : Skill.values()) {
            int count = Math.max(0, a.getOrDefault(skill,0));
            attempts.put(skill,count);
            correct.put(skill,Math.min(count,Math.max(0,c.getOrDefault(skill,0))));
        }
    }
    LocalDate lastPlayed() { return lastPlayed; }
}
