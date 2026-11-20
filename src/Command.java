public class Command {
    private String target;
    private CommandWord word;

    //so we have the word itself which is the command, and the target which is what
    //to do it on
    //so: GO NORTH, TAKE passport
    //but not alll of the command need target (like help) so it can be null


    public Command(CommandWord word, String target) {
        this.word = word;
        this.target = target;
    }

    public CommandWord getWord() {
        return word;
    }
    public String getTarget() {
        return target;
    }

    public boolean hasTarget() {
        return target != null;
    }
}
