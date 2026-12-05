
/**
 * Parses commands entered by the player.
 */
public class CommandParser {

    /**
     * Separates the command word from its target.
     *
     * @param userinput the player's input
     * @return the parsed command
     */
    public Command parse(String userinput) {

        if (userinput == null || userinput.isBlank()) {
            return new Command(CommandWord.UNKNOWN, null);
        }

        String[] words = userinput.trim().split("\\s+", 2);

        CommandWord word = CommandWord.fromString(words[0]);

        String target = null;

        if (words.length > 1) {
            target = words[1].trim().replaceAll("\\s+", " ");
        }

        return new Command(word, target);
    }
}
