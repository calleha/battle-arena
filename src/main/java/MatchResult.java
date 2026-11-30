import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MatchResult {
    private String playerName;
    private String playerCharacter;
    private String computerCharacter;
    private String winnerName;
    private int    rounds;
    private LocalDateTime date;

    public MatchResult(String playerName, String playerCharacter, String computerCharacter, String winnerName, int rounds, LocalDateTime date) {
        this.playerName        = playerName;
        this.playerCharacter   = playerCharacter;
        this.computerCharacter = computerCharacter;
        this.winnerName        = winnerName;
        this.rounds            = rounds;
	this.date              = date;
    }

    @Override
    public String toString() {
	return String.format("%s (%s) vs Computer (%s): %s won in %d rounds. Finished at %s",
		      clean(playerName), playerCharacter, computerCharacter,
		      clean(winnerName), rounds, dateToString(date));
    }
    
    public String toCsv() {
	return String.join(",", clean(playerName), playerCharacter, computerCharacter,
			   clean(winnerName), String.valueOf(rounds), dateToString(date));
    }

    public static MatchResult fromCsv(String line) {
	String[] values = line.split(",", -1);
	if (values.length != 6) throw new IllegalArgumentException("Bad Line: " + line);
	return new MatchResult(values[0], values[1], values[2], values[3], Integer.parseInt(values[4]), LocalDateTime.parse(values[5], dateFormat));
    }

    private static String clean(String s) { return s.replace(",", ";"); }

    private static String dateToString(LocalDateTime date) { return String.format("%tF %tT", date, date); }
    private static DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String getPlayerName()        { return playerName; }
    public String getPlayerCharacter()   { return playerCharacter; }
    public String getComputerCharacter() { return computerCharacter; }
    public String getWinnerName()        { return winnerName; }
    public int    getRounds()            { return rounds; }
    public LocalDateTime getDate()       { return date; }
}
