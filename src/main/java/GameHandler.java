import java.util.Random;

public class GameHandler {
    private static Random random = new Random();
    
    public static GameCharacter create(CharacterType type, String name) {
	return switch (type) {
	    case MAGE -> new Mage(name, "Mage", 90, 90, 90, 90, 5, 15);
	    case TITAN -> new Titan(name, "Titan", 140, 140, 40, 40, 5, 20);
	    default -> new Warrior(name, "Warrior", 120, 120, 60, 60, 8, 18);
	};
    }

    public static CharacterType computerChoice() {
	int computerChoice = random.nextInt(3);
	return switch (computerChoice) {
	    case 1 -> CharacterType.MAGE;
	    case 2 -> CharacterType.TITAN;
	    default -> CharacterType.WARRIOR;
	};
    }
}
