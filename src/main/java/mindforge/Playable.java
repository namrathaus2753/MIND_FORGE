package mindforge;

import java.util.List;

/** Contract implemented by every playable game mode. */
public interface Playable {
    List<Question> questions();
}
