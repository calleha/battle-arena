import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

public class GameTest {

    private Warrior tank(String name) {
	return new Warrior(name, "Warrior", 100_000, 100_000, 60, 60, 8, 18);
    }
    private Game game(GameCharacter player, GameCharacter computer, String input) {
        return new Game(player, computer, new Scanner(input));
    }
    
    @Test
    void gameIsNotOverWhileBothAreAlive() {
        Game game = game(tank("Hero"), tank("Computer"), "");
        assertFalse(game.isGameOver());
    }
 
    @Test
    void gameIsOverAndComputerWinsWhenPlayerDies() {
        Warrior player = tank("Hero");
        Warrior computer = tank("Computer");
        player.setHp(0);
        Game game = game(player, computer, "");
 
        assertTrue(game.isGameOver());
        assertSame(computer, game.getWinner());
    }
 
    @Test
    void gameIsOverAndPlayerWinsWhenComputerDies() {
        Warrior player = tank("Hero");
        Warrior computer = tank("Computer");
        computer.setHp(0);
        Game game = game(player, computer, "");
 
        assertTrue(game.isGameOver());
        assertSame(player, game.getWinner());
    }
}
