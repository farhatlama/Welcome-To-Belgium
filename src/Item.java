
/**
 * Represents an item that the player can collect in the game.
 */
public class Item {

    /** The name of the item. */
    private final String name;

    /** The description of the item. */
    private final String description;

    /**
     * Creates an item with a name and description.
     *
     * @param name the item name
     * @param description the item description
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
     * Returns the item name.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the item description.
     *
     * @return the item description
     */
    public String getDescription() {
        return description;
    }
}
