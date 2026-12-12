/**
turns the line the player typed into a command

@author Lama Farhat
 */
public class CommandParser {

    /**
    splits the player's input into command word and a target
    extra spaces or upper and lower case don't matter

    @param userinput -> the line the user typed in
    @return the command, with UNKNOWN as its word if the first word is not a known command
     */

    public Command parse(String userinput) {

        String[] words = userinput.trim().split("\\s+", 2);
        // now its divided into command and target

        CommandWord word = CommandWord.fromString(words[0]);
        String target = null;
        if(words.length >1){
            target = words[1].replaceAll("\\s+", " ");
        }
        return new Command(word, target);
    }
}