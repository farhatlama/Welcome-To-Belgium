
/**
 * Represents a seller who sells items to the player.
 */
public class Seller extends Person {

    /** Name of the shop shown in the seller's greeting. */
    private final String shopName;

    /** Item sold by this seller, or null when the seller only greets players. */
    private final Item stock;

    /** Price of the stocked item in euros. */
    private final int price;

    /**
     * Creates a seller who has no item for sale.
     *
     * @param name the seller's name
     * @param description the seller's greeting or description
     * @param shopName the nonblank shop name
     * @throws IllegalArgumentException if the shop name is null or blank
     */
    public Seller(String name, String description, String shopName) {
        super(name, description);

        if (shopName == null || shopName.isBlank()) {
            throw new IllegalArgumentException("Shop name cannot be empty.");
        }

        this.shopName = shopName;
        this.stock = null;
        this.price = 0;
    }

    /**
     * Creates a seller with one item available for purchase.
     *
     * @param name the seller's name
     * @param description the seller's greeting or description
     * @param shopName the nonblank shop name
     * @param stock the item sold by this seller
     * @param price the nonnegative price in euros
     * @throws IllegalArgumentException if the shop name is blank, stock is null,
     *         or the price is negative
     */
    public Seller(String name, String description, String shopName,
                  Item stock, int price) {
        super(name, description);

        if (shopName == null || shopName.isBlank()) {
            throw new IllegalArgumentException("Shop name cannot be empty.");
        }
        if (stock == null) {
            throw new IllegalArgumentException("Stock cannot be null.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        this.shopName = shopName;
        this.stock = stock;
        this.price = price;
    }

    /**
     * Returns the name of this seller's shop.
     *
     * @return the shop name
     */
    public String getShopName() {
        return shopName;
    }

    /**
     * Checks whether this seller sells the requested item.
     *
     * @param itemName the requested item name
     * @return true if the seller has that item
     */
    public boolean sells(String itemName) {
        return stock != null
                && itemName != null
                && stock.getName().equalsIgnoreCase(itemName.trim());
    }

    /**
     * Displays the seller's welcome message.
     *
     * @param player the interacting player
     * @return the welcome message
     */
    @Override
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        return getName() + ": Welcome to " + shopName
                + "! " + getDescription();
    }

    /**
     * Handles a purchase from the seller.
     *
     * @param player the player making the purchase
     * @return a message describing the result
     */
    public String buy(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (stock == null) {
            return getName() + ": Nothing is available for sale.";
        }

        if (stock instanceof Pass
                && player.getInventory().has(stock.getName())) {
            return getName() + ": You already have " + stock.getName() + ".";
        }

        if (player.getMoney() < price) {
            return getName() + ": You don't have enough money.";
        }

        if (player.mustKeepReservedFunds(price, stock.getName())) {
            return getName() + ": You need to keep money for your "
                    + player.getReservedItemName() + ".";
        }

        if (!player.spendFor(price, stock.getName())) {
            return getName() + ": You don't have enough money.";
        }

        player.getInventory().add(stock.copy());

        return getName() + ": You bought " + stock.getName()
                + " for EUR " + price + ".";
    }
}
