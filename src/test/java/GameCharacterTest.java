import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameCharacterTest {
    @Test
    void hpStaysBetweenZeroAndMaxHp() {
        GameCharacter warrior = GameHandler.create(CharacterType.WARRIOR, "Test");

        warrior.setHp(-50);
        assertEquals(0, warrior.getHp());
        assertFalse(warrior.isAlive());

        warrior.setHp(999);
        assertEquals(120, warrior.getHp());
        assertTrue(warrior.isAlive());
    }
}
