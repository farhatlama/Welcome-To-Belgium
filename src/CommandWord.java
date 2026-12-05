
/**
 * Lists all commands that the game understands.
 */
public enum CommandWord {
    GO,
    LOOK,
    TAKE,
    DROP,
    INVENTORY,
    TALK,
    BUY,
    USE,
    WAIT,
    THINK,
    HELP,
    QUIT,
    UNKNOWN;


    /**
     * Converts a string into a command word.
     *
     * @param s the command entered by the player
     * @return the matching command word, or UNKNOWN
     */
    public static CommandWord fromString(String s) {
        for (CommandWord word : values()) {
            if (word.name().equalsIgnoreCase(s)) {
                return word;
            }
        }

        return UNKNOWN;
    }
}
