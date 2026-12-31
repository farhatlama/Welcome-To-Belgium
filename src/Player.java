
/**
 * Represents the player in the game.
 * Manages the player's location, inventory, money and energy.
 */
public class Player {

    /** Maximum energy the player can have. */
    private static final int MAX_ENERGY = 100;

    /** Amount of money the player starts with. */
    private static final int START_MONEY = 100;

    /** The player's current location. */
    private Location currentLocation;

    /** The player's inventory. */
    private final Inventory inventory = new Inventory();

    /** The player's available money. */
    private int money = START_MONEY;

    /** The player's current energy. */
    private int energy = MAX_ENERGY;

    /** Essential item kept affordable by the travel reserve. */
    private String reservedItem;

    /** Amount of money reserved for the essential item. */
    private int reservedAmount;

    /** Item that must be purchased before the reserved item. */
    private String prerequisiteItem;

    /** Amount reserved for the prerequisite item. */
    private int prerequisiteAmount;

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
        currentLocation = start;
    }

    /**
     * Returns the player's current location.
     *
     * @return the current location
     */
    public Location getLocation() {
        return currentLocation;
    }

    /**
     * Changes the player's current location.
     *
     * @param location the new location
     * @throws IllegalArgumentException if the location is null
     */
    public void setLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null.");
        }
        currentLocation = location;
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
        return spendFor(amount, null);
    }

    /**
     * Spends money while accounting for the item being purchased.
     *
     * @param amount the amount to spend
     * @param purchasedItemName the item being purchased, or null
     * @return true if the purchase is affordable and the spending succeeded
     */
    public boolean spendFor(int amount, String purchasedItemName) {
        if (amount < 0 || amount > money) {
            return false;
        }

        if (mustKeepReservedFunds(amount, purchasedItemName)) {
            return false;
        }

        money -= amount;
        return true;
    }

    /**
     * Checks whether a purchase would spend money reserved for travel.
     *
     * @param amount the amount to spend
     * @param purchasedItemName the item being purchased, or null
     * @return true if the amount is affordable but spending it would break the reserve
     */
    public boolean mustKeepReservedFunds(
            int amount,
            String purchasedItemName
    ) {
        if (amount < 0 || amount > money) {
            return false;
        }

        String purchaseName = purchasedItemName == null
                ? null : purchasedItemName.trim();
        if (reservedItem == null || inventory.has(reservedItem)
                || sameName(purchaseName, reservedItem)) {
            return false;
        }

        int requiredReserve = reservedAmount;
        if (prerequisiteItem != null && !inventory.has(prerequisiteItem)
                && !sameName(purchaseName, prerequisiteItem)) {
            requiredReserve += prerequisiteAmount;
        }

        return money - amount < requiredReserve;
    }

    private boolean sameName(String first, String second) {
        return first != null && second != null
                && first.equalsIgnoreCase(second);
    }

    /**
     * Returns the item whose purchase is funded by the reserve.
     *
     * @return the reserved item name, or null if no reserve has been set
     */
    public String getReservedItemName() {
        return reservedItem;
    }

    /**
     * Reserves money for an essential item and its prerequisite purchase.
     *
     * @param itemName the essential item name
     * @param amount the essential item's price
     * @param prerequisiteName the item that must be bought first
     * @param prerequisitePrice the prerequisite item's price
     * @throws IllegalArgumentException if a name or amount is invalid
     */
    public void reserveFundsFor(
            String itemName,
            int amount,
            String prerequisiteName,
            int prerequisitePrice
    ) {
        if (itemName == null || itemName.isBlank() || amount < 0
                || prerequisiteName == null || prerequisiteName.isBlank()
                || prerequisitePrice < 0) {
            throw new IllegalArgumentException("Invalid purchase reserve.");
        }

        reservedItem = itemName;
        reservedAmount = amount;
        prerequisiteItem = prerequisiteName;
        prerequisiteAmount = prerequisitePrice;
    }

    /**
     * Checks whether the player has run out of money.
     *
     * @return true if the player has no money left
     */
    public boolean isBroke() {
        return money < GameEconomy.CHEAPEST_ITEM_PRICE;
    }
}
