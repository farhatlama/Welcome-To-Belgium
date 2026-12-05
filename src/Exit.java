public class Exit {
    private Location destination;
    private String requiredItem;

    public Exit(Location destination, String requiredItem) {
        this.destination = destination;
        this.requiredItem = requiredItem;
    }

    public Location getDestination() {
        return destination;
    }

    public String getRequiredItem() {
        return requiredItem;
    }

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
