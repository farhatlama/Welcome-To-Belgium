
/**
 * Represents an item that the player can collect in the game.
 */
public abstract class Item {

    /** Display name used to identify the item in the world and inventory. */
    private final String name;

    /** Player-facing description of the item. */
    private final String description;

    /**
     * Creates an item with a name and description.
     *
     * @param name the nonblank item name
     * @param description the nonblank item description
     * @throws IllegalArgumentException if either value is null or blank
     */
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

    /**
     * Returns this item's name.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns this item's description.
     *
     * @return the item description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Applies this item's effect to a player.
     *
     * @param player the player using the item
     * @return a message describing the result
     */
    public abstract String use(Player player);

    /**
     * Creates an independent copy of this item.
     *
     * @return a copy with the same item data
     */
    public abstract Item copy();

    /**
     * Checks whether this item grants access to a destination.
     *
     * @param destination the destination being checked
     * @return true if this item grants access, otherwise false
     */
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
