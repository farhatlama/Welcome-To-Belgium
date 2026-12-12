/**
the commands the game understands
@author Lama Farhat
 */

public enum CommandWord { //list of commands the game understands
    /** move in a direction */
    GO,
    /** describe the current location */
    LOOK,
    /** pick up item and adds it to inventory */
    TAKE,
    /** drops item from inventory */
    DROP,
    /** lists of items in the inventory ; what the player is carrying */
    INVENTORY,
    /** talk to a person */
    TALK,
    /** buy item from a seller */
    BUY ,
    /** use item from inventory */
    USE ,
    /** wait for a while */
    WAIT ,
    /** show the player's thoughts about the current location */
    THINK ,
    /** shows the goal, rules and commands */
    HELP,
    /** ends the game */
    QUIT,
    /** unknown */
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


