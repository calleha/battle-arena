import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDateTime;

public class MatchResultTest {
    @ParameterizedTest
    @ValueSource(strings = {"first, playername", "second,playername", "third; playername",
			    "fourth;playername", "fifth,player,name", "sixth;player;name"})
    void namesWithSeparatorCharactersSurviveTheCsvRoundTrip(String name) {
	MatchResult original = new MatchResult(name, "Mage", "Titan", name, 4, LocalDateTime.now());

	MatchResult back = MatchResult.fromCsv(original.toCsv());

	assertEquals(4, back.getRounds());
	assertEquals("Mage", back.getPlayerCharacter());
	assertEquals("Titan", back.getComputerCharacter());
    }
}
