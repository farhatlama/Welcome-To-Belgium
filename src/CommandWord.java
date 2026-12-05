public enum CommandWord { //list of commands the game understands
    GO, LOOK, TAKE, DROP, INVENTORY, TALK, BUY , USE , WAIT , THINK , HELP, QUIT, UNKNOWN;

    //static , belongs to the enum, gives back one of the eight values (commandword), input is string s
    public static CommandWord fromString(String s) {
        for (CommandWord word : CommandWord.values()) { //going over the values in the enum and checking if they match the input
            if (word.name().equalsIgnoreCase(s)) { //doing .name changes the enum value to a string, then we compare the input to that
                return word; //if they match, return the word
            }

        }
        return UNKNOWN; //if they dont match
    }
}


