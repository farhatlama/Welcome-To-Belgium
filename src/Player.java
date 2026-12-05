
/**
 * Represents the player in the game.
 * Manages the player's location, inventory, money and energy.
 */
public class Player {

    /** Maximum energy the player can have. */
    private static final int MAX_ENERGY = 100;

    /** Amount of money the player starts with. */
    private static final int START_MONEY = 100;

    /** Minimum amount needed to afford the cheapest item. */
    private static final int MINIMUM_ITEM_PRICE = 4;

    /** The player's current location. */
    private Location current;

    /** The player's inventory. */
    private final Inventory inventory = new Inventory();

    /** The player's available money. */
    private int money = START_MONEY;

    /** The player's current energy. */
    private int energy = MAX_ENERGY;

    /**
     * Creates a player at the specified starting location.
     *
     * @param start the player's starting location
     * @throws IllegalArgumentException if the starting location is null
     */
    public Player(Location start) {
        if (start == null) {
            throw new IllegalArgumentException("Starting location cannot be null.");
        }
        current = start;
    }

    /**
     * Returns the player's current location.
     *
     * @return the current location
     */
    public Location getLocation() {
        return current;
    }

    /**
     * Changes the player's current location.
     *
     * @param loc the new location
     * @throws IllegalArgumentException if the location is null
     */
    public void setLocation(Location loc) {
        if (loc == null) {
            throw new IllegalArgumentException("Location cannot be null.");
        }
        current = loc;
    }

    /**
     * Returns the player's inventory.
     *
     * @return the player's inventory
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Returns the player's available money.
     *
     * @return the amount of money
     */
    public int getMoney() {
        return money;
    }

    /**
     * Returns the player's current energy.
     *
     * @return the current energy
     */
    public int getEnergy() {
        return energy;
    }

    /**
     * Changes the player's energy while keeping it between zero and maximum energy.
     *
     * @param amount the amount of energy to add or subtract
     */
    public void changeEnergy(int amount) {
        energy = (int) Math.max(0L,
                Math.min((long) energy + amount, MAX_ENERGY));
    }

    /**
     * Attempts to spend the specified amount of money.
     *
     * @param amount the amount of money to spend
     * @return true if the money was successfully spent, otherwise false
     */
    public boolean spend(int amount) {
        if (amount < 0 || amount > money) {
            return false;
        }

        money -= amount;
        return true;
    }

    /**
     * Checks whether the player can afford the cheapest item.
     *
     * @return true if the player has less than the minimum required money
     */
    public boolean isBroke() {
        return money < MINIMUM_ITEM_PRICE;
    }
}
