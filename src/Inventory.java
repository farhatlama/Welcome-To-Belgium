import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player's inventory.
 * Stores items that the player collects during the game.
 */
public class Inventory {

    /**
     * The list of items currently stored in the inventory.
     */
    private final List<Item> items = new ArrayList<>();

    /** Creates an empty inventory. */
    public Inventory() {
    }

    /**
     * Adds an item to the inventory.
     *
     * @param item the item to be added
     * @throws IllegalArgumentException if the item is null
     */
    public void add(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add a null item.");
        }

        items.add(item);
    }

    /**
     * Removes an item from the inventory by its name.
     *
     * @param name the name of the item to remove
     * @return the removed item, or null if the item is not found
     */
    public Item remove(String name) {
        if (name == null) {
            return null;
        }

        for (int index = 0; index < items.size(); index++) {
            Item item = items.get(index);

            if (item.getName().equalsIgnoreCase(name)) {
                return items.remove(index);
            }
        }

        return null;
    }

    /**
     * Checks whether the inventory contains an item with the given name.
     *
     * @param name the name of the item to check
     * @return true if the item exists, otherwise false
     */
    public boolean has(String name) {
        if (name == null) {
            return false;
        }

        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }
    /**
     * Returns a copy of all items in the inventory.
     *
     * @return a copy of the inventory items
     */
    public List<Item> getItems() {
        return new ArrayList<>(items);
    }
    /**
     * Creates a description of all items in the inventory.
     *
     * @return a message listing the items, or a message indicating that the inventory is empty
     */
    public String describe() {
        if (items.isEmpty()) {
            return "You're not carrying anything.";
        }

        StringBuilder description = new StringBuilder("You have:");

        for (Item item : items) {
            description.append("\n- ").append(item.getName());
        }

        return description.toString();
    }
}
