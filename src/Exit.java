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
        return requiredItem == null || p.getInventory().has(requiredItem); //can pass returns twue only in two cases, if the exit doesnt require an item or if the user has it
    }
}
