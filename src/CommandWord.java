public enum CommandWord {
    GO, LOOK, TAKE, DROP, INVENTORY, HELP, QUIT, UNKNOWN;


    public static CommandWord fromString(String s) {
        for (CommandWord word : CommandWord.values()) {
            if (word.name().equalsIgnoreCase(s)) { //going over the values in the enum and checking if they match the input
                return word; //if they match, return the word
            }

        }
        return UNKNOWN; //if they dont match
    }
}



