/**
a pathway out of current location, leading to another location
an exit can be locked, the player would need a certain item to unlock it

@author Lama Farhat
 */
public class Exit {
   /** the location the exit leads to */
    private Location destination;
    /** the name of the item/access needed to use this exit. null if nothing is needed */
    private String requiredItem;
    /** the name of the metro line/train, null for walking exits */
    private String lineName;
    /** the strike state, how many moves the strike still lasts, starts at 0*/
    private int strikeState = 0;

    /**
     *creates an exit to a location
     * @param destination -> location user is going to
     * @param requiredItem -> item required to get to the destination
     * @param lineName -> name of metro line/train, null for walking exits
     */
    public Exit(Location destination, String requiredItem, String lineName) {
        this.destination = destination;
        this.requiredItem = requiredItem;
        this.lineName = lineName;
    }

    /**
    creates an exit to a location.
     It uses the previous constructor, and sets lineName as null since it is for walking exits (thus no lineName exists)

    @param destination -> the location the exit leads to
    @param requiredItem -> item/access needed, null if nothing is needed

     */
    public Exit(Location destination, String requiredItem) {
        this( destination, requiredItem, null);
    }

    /**
     * getting the lineName
     * @return -> returning the line name
     */
    public String getLineName() {
        return lineName;
    }

    /**
     * starts a strike
     * @param turns -> hhow many moves the strike lasts
     */

    public void startStrike(int turns) {
        strikeState = turns;
    }

    /**
     * checking if the line is on strike
     * @return -> returns true if the line is on strike and false if it is not
     */

    public boolean isOnStrike() {
        if (strikeState > 0){
            return true;
        }
        return false;
    }

    /**
     * if strike is on, it decreases the strikestate until strike ends (strikeState becomes 0)
     */
    public void tick(){
        if (strikeState > 0){
            strikeState--;
        }
    }
    /**
    return the location exit leads to
    @return the destination
     */
    public Location getDestination() {
        return destination;
    }

    /**
    returns what is needed to use this exit
    @return the name of the required item/access, null if nothing is needed
     */
    public String getRequiredItem() {
        return requiredItem;
    }

    /**
    checks whether the player can use this exit
    the player can pass is nothing is needed, or if they carry the required item/pass

    @param p -> player who wants to go through
    @return true if the player can pass, false otherwise
     */

    public boolean canPass(Player p) {
        if (requiredItem == null) {
            return true;
        }
        for (Item i : p.getInventory().getItems()) {
            //either the player has the items itself, or a pass that gives access
            if (i.getName().equalsIgnoreCase(requiredItem) || i.allowsAccess(requiredItem)) {
                return true;
            }
        }
        return false;
    }
}
