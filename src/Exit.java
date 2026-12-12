/*
a pathway our of current location, leading to another location
an exit can be locked, the player would need a certain item to unlock it

@author Lama Farhat
 */
public class Exit {
    private Location destination; // the location the exit leads to
    private String requiredItem; // the namee of the item/acccess needed to use this exit. null if nothing is needed

    /*
    created an exit to a location

    @param destination -> the location the exit leads to
    @param requiredItem -> item/access needed, null if nothing is needed
     */
    public Exit(Location destination, String requiredItem) {
        this.destination = destination;
        this.requiredItem = requiredItem;
    }
    /*
    return the location exit leads to
    @return the destination
     */

    public Location getDestination() {
        return destination;
    }

    /*
    returns what is needed to use this exit
    @return the name of the required item/access, null if nothing is needed
     */
    public String getRequiredItem() {
        return requiredItem;
    }

    /*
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
