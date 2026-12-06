package mindforge;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Tiny assertions with no JUnit dependency, runnable from the command line. */
public final class SmokeTest {
    public static void main(String[] args) throws Exception {
        for (Game game : List.of(new LogicGame(),new AptitudeGame(),new PatternGame())) {
            if (game.questions().size()!=5) throw new AssertionError(game.title()+" should have five questions");
            for (Question q : game.questions()) {
                if (q.options().size()!=4 || q.explanation().isBlank()) throw new AssertionError("Bad question");
            }
        }
        Path dir=Files.createTempDirectory("mindforge-test");
        ProfileStore store=new ProfileStore(dir);
        UserProfile profile=store.loadOrCreate("Tester_01");
        profile.recordRound(Skill.LOGIC, 3, 5);
        store.save(profile);
        UserProfile reloaded=store.loadOrCreate("Tester_01");
        if (reloaded.xp()!=300 || reloaded.accuracy(Skill.LOGIC)!=60 || reloaded.streak()<1)
            throw new AssertionError("Profile persistence failed");
        if (new AptitudeGame().questions().get(0).isCorrect(1)==false)
            throw new AssertionError("Question answer mismatch");
        System.out.println("PASS: game content, answer checking, profile save and load.");
    }
}
