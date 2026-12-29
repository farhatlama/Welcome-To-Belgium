
/**
 * Represents a seller who sells items to the player.
 */
public class Seller extends Person {

    private final String shopName;
    private final Item stock;
    private final int price;

    public Seller(String name, String description, String shopName) {
        super(name, description);

        if (shopName == null || shopName.isBlank()) {
            throw new IllegalArgumentException("Shop name cannot be empty.");
        }

        this.shopName = shopName;
        this.stock = null;
        this.price = 0;
    }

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
