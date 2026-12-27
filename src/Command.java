/**
A command typed by the player, the command word and what it applies to, like GO and "north"
 @author Lama Farhat
 */
public class Command {
    /** what command applies to; direction, item, or null*/
    private String target;
    /** the command word */
    private CommandWord word;

    //so we have the word itself which is the command, and the target which is what to do it on
    //so: GO NORTH, TAKE passport
    //but not all of the command need target (like help) so it can be null

    /**
    creates command from the command word and target
    @param word the command word
    @param target -> what the command applies to, null if there is no target
     */
    public Command(CommandWord word, String target) {
        this.word = word;
        this.target = target;
    }

    /**
     returns the command word
    @return the command word
     */
    public CommandWord getWord() {
        return word;
    }
    /**
     * returns the target of the command
    @return the target, or null if there is no target
     */
    public String getTarget() {
        return target;
    }

    /**
    checks whether the player typed something after the command word
    @return true -> if command has a target, false otherwise
     */
    public boolean hasTarget() {
        return target != null;
    }
}
