
/**
 * Represents an item that the player can collect in the game.
 */
public class Item {

    private final String name;
    private final String description;

    public Item(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Item description cannot be empty.");
        }

        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String use(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        return "You cannot use " + name + ".";
    }

    public Item copy() {
        return new Item(name, description);
    }

    public boolean allowsAccess(String destination) {
        return false;
    }

    /**
     * Checks whether this item can be dropped.
     *
     * @return true if the item can be dropped
     */
    public boolean canDrop() {
        return true;
    }
}
