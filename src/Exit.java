
/**
 * Represents an exit connecting one location to another.
 */
public class Exit {

    private final Location destination;
    private final String requiredItem;

    /**
     * Creates an exit with an optional item or pass requirement.
     *
     * @param destination the destination location
     * @param requiredItem the required item name or pass access
     */
    public Exit(Location destination, String requiredItem) {
        if (destination == null) {
            throw new IllegalArgumentException("Destination cannot be null.");
        }

        this.destination = destination;
        this.requiredItem = requiredItem;
    }

    public Location getDestination() {
        return destination;
    }

    public String getRequiredItem() {
        return requiredItem;
    }

    /**
     * Checks whether the player can use this exit.
     *
     * @param player the player attempting to move
     * @return true if the player meets the requirement
     */
    public boolean canPass(Player player) {
        if (player == null) {
            return false;
        }

        if (requiredItem == null) {
            return true;
        }

        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equalsIgnoreCase(requiredItem)
                    || item.allowsAccess(requiredItem)) {
                return true;
            }
        }

        return false;
    }
}
