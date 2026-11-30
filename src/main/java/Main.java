import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDateTime;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {

	try { Server server = new Server(5000); server.start(); }
	catch (IOException e) { System.err.println("Could not start server: " + e.getMessage()); }
	Client client = new Client("localhost", 5000);

	System.out.print("Write the name of your character: ");
	String name = scanner.nextLine().trim();

	do {
	    System.out.println("Choose your character: WARRIOR (default) | MAGE | TITAN");
	    CharacterType type = CharacterType.WARRIOR;
	    
	    try { type = CharacterType.valueOf(scanner.nextLine().trim().toUpperCase()); }
	    catch (IllegalArgumentException | NullPointerException e) {
		System.out.println("No character chosen; proceeding as " + type);
	    }
	    
	    GameCharacter player = GameHandler.create(type, name);
	    GameCharacter computer = GameHandler.create(GameHandler.computerChoice(), "Computer");
	    Game game = new Game(player, computer, scanner);
	    game.start();

	    MatchResult result = new MatchResult(
		name, player.getCharacterType(), computer.getCharacterType(),
		game.getWinner().getName(), game.getRoundCount(), LocalDateTime.now());
	    client.sendResult(result);
	    System.out.println(result.toString());
	    
	    System.out.print("Begin new game? (Y/n) ");
	} while (!scanner.nextLine().equalsIgnoreCase("n"));

	FileHandler.showHistory();
    }
}
