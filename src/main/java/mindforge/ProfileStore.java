package mindforge;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;
import java.util.Properties;

/** Local Properties storage, deliberately separate from the Git repository. */
public final class ProfileStore {
    private final Path dir;
    public ProfileStore() { this(Path.of(System.getProperty("user.home"), ".mindforge", "profiles")); }
    public ProfileStore(Path dir) { this.dir=dir; }
    private Path file(String username) { return dir.resolve(username + ".properties"); }
    public UserProfile loadOrCreate(String username) throws IOException {
        UserProfile profile = new UserProfile(username);
        Path path = file(username);
        if (!Files.exists(path)) return profile;
        Properties properties = new Properties();
        try (InputStream in=Files.newInputStream(path)) { properties.load(in); }
        try {
            Map<Skill,Integer> attempts = new EnumMap<>(Skill.class);
            Map<Skill,Integer> correct = new EnumMap<>(Skill.class);
            for (Skill skill:Skill.values()) {
                attempts.put(skill, Integer.parseInt(properties.getProperty(skill.name()+".attempts","0")));
                correct.put(skill, Integer.parseInt(properties.getProperty(skill.name()+".correct","0")));
            }
            String date=properties.getProperty("lastPlayed","");
            profile.restore(Integer.parseInt(properties.getProperty("xp","0")),
                Integer.parseInt(properties.getProperty("streak","0")),
                date.isEmpty()?null:LocalDate.parse(date),attempts,correct);
        } catch (RuntimeException ex) {
            throw new IOException("Saved profile is damaged or incompatible: " + path, ex);
        }
        return profile;
    }
    public void save(UserProfile profile) throws IOException {
        Files.createDirectories(dir);
        Properties properties = new Properties();
        properties.setProperty("xp",Integer.toString(profile.xp()));
        properties.setProperty("streak",Integer.toString(profile.streak()));
        properties.setProperty("lastPlayed",profile.lastPlayed()==null?"":profile.lastPlayed().toString());
        for(Skill skill:Skill.values()) {
            properties.setProperty(skill.name()+".attempts",Integer.toString(profile.attempts(skill)));
            properties.setProperty(skill.name()+".correct",Integer.toString(profile.correct(skill)));
        }
        try (OutputStream out=Files.newOutputStream(file(profile.username()))) {
            properties.store(out,"MindForge local practice progress");
        }
    }
}
