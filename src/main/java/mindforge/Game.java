package mindforge;

/** Shared identity for all puzzle modes. */
public abstract class Game implements Playable {
    private final String title;
    private final Skill skill;
    protected Game(String title, Skill skill) {
        this.title = title;
        this.skill = skill;
    }
    public final String title() { return title; }
    public final Skill skill() { return skill; }
}
