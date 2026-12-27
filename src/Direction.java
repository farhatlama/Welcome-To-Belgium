/**
 * the four directions the player can move in
 */
public enum Direction {
    /** moves north*/
    NORTH,
    /** moves east*/
    EAST,
    /** moves south*/
    SOUTH,
    /** moves west*/
    WEST;


/**
 * Finds direction that matches the inputed text, ignoring upper and lower cases
    @param s -> direction player inputed
    @return -> the matching direction, or null if input does not match a direction
 */
public static Direction fromString(String s){
    for (Direction direction : Direction.values()){
        if (direction.name().equalsIgnoreCase(s)){
            return direction;
        }
    }
    return null;
}
}