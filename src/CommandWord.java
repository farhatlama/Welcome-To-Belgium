/**
the commands the game understands
@author Lama Farhat
 */

public enum CommandWord { //list of commands the game understands
    GO, //move in a direction
    LOOK, //describe the current location
    TAKE, //pick up item and adds it to inventory
    DROP, // drops item from inventory
    INVENTORY, //lists of items in the inventory ; what the player is carrying
    TALK, // talk to a person
    BUY , //buy item from a seller
    USE , //use item from inventory
    WAIT , //wait for a while
    THINK , //show the player's thoughts about the current location
    HELP, //shows the goal, rules and commands
    QUIT, //ends the game
    UNKNOWN;


    /**
    finds the command word that matches the input, ignores upper and lower case
    @param s the word the player types as the command
    @return the matching command word, or unknown if none match
     */
    public static CommandWord fromString(String s) {
        for (CommandWord word : CommandWord.values()) { //going over the values in the enum and checking if they match the input
            if (word.name().equalsIgnoreCase(s)) { //doing .name changes the enum value to a string, then we compare the input to that
                return word; //if they match, return the word
            }

        }
        return UNKNOWN; //if they dont match
    }
}


