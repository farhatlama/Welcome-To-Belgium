public class CommandParser {

    /*
    @param userinput, @return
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