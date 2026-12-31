
/**
 * Represents an official person who exchanges documents with the player.
 */
public class Official extends Person {

    /** Item required for the document exchange, or null without an exchange. */
    private final String requiredItem;

    /** Item awarded when the required item is provided, or null without an exchange. */
    private final Item reward;

    /**
     * Creates an official without an item exchange.
     *
     * @param name the official's name
     * @param description the official's description
     */
    public Official(String name, String description) {
        super(name, description);
        this.requiredItem = null;
        this.reward = null;
    }

    /**
     * Creates an official who exchanges a required item for a reward.
     *
     * @param name the official's name
     * @param description the official's description
     * @param requiredItem the item required from the player
     * @param reward the item given to the player
     */
    public Official(String name, String description,
                    String requiredItem, Item reward) {
        super(name, description);

        if (requiredItem == null || requiredItem.isBlank()) {
            throw new IllegalArgumentException("Required item cannot be empty.");
        }

        if (reward == null) {
            throw new IllegalArgumentException("Reward cannot be null.");
        }

        this.requiredItem = requiredItem;
        this.reward = reward;
    }

    /**
     * Handles the exchange between the official and the player.
     *
     * @param player the player interacting with the official
     * @return a message describing the result
     */
    @Override
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (requiredItem == null || reward == null) {
            return getName() + ": " + getDescription();
        }

        Inventory inventory = player.getInventory();

        if (!inventory.has(requiredItem)) {
            return getName() + ": You need " + requiredItem + ".";
        }

        inventory.remove(requiredItem);
        inventory.add(reward);

        return getName() + ": Thank you! Here is your "
                + reward.getName() + ".";
    }
}
