import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Set;
import java.util.EnumSet;

public class GameHandlerTest {
    @Test
    void computerChoiceEventuallyReturnsEveryType() {
        Set<CharacterType> seen = EnumSet.noneOf(CharacterType.class);
        for (int i = 0; i < 500; i++) {
            seen.add(GameHandler.computerChoice());
        }
        assertEquals(EnumSet.allOf(CharacterType.class), seen);
    }
}
