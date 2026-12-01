import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDateTime;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {

	try { Server server = new Server(5000); server.start(); }
	catch (IOException e) { System.err.println("Could not start server: " + e.getMessage()); }
	Client client = new Client("localhost", 5000);

	System.out.println(TextColor.CYAN + "\n=================================" +
                           "\n          BATTLE ARENA" +
                           "\n=================================\n" + TextColor.RESET);
	
	System.out.print(TextColor.GREEN + "Write the name of your character: " + TextColor.RESET);
	String name = scanner.nextLine().trim();

	do {
	    System.out.println(TextColor.GREEN + "Choose your character: " +
                               TextColor.YELLOW + "WARRIOR (default) | MAGE | TITAN" + TextColor.RESET);
	    CharacterType type = CharacterType.WARRIOR;
	    
	    try { type = CharacterType.valueOf(scanner.nextLine().trim().toUpperCase()); }
	    catch (IllegalArgumentException | NullPointerException e) {
		System.out.println(TextColor.RED + "No character chosen; proceeding as " +
				   TextColor.YELLOW + type + TextColor.RESET);
	    }
	    
	    GameCharacter player = GameHandler.create(type, name);
	    GameCharacter computer = GameHandler.create(GameHandler.computerChoice(), "Computer");
	    Game game = new Game(player, computer, scanner);
	    game.start();

	    MatchResult result = new MatchResult(
		name, player.getCharacterType(), computer.getCharacterType(),
		game.getWinner().getName(), game.getRoundCount(), LocalDateTime.now());
	    client.sendResult(result);
	    System.out.println(TextColor.CYAN + "Match result: " + TextColor.WHITE + result.toString() +
			       TextColor.RESET);
	    
	    System.out.print(TextColor.GREEN + "\nBegin new game? (Y/n) " + TextColor.RESET);
	} while (!scanner.nextLine().equalsIgnoreCase("n"));

	FileHandler.showHistory();
    }
}
