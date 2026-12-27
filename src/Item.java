
/**
 * Represents an item that the player can collect in the game.
 */
public abstract class Item {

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

    public abstract String use(Player player);

    public abstract Item copy();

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
