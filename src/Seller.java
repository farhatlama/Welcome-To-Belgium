
/**
 * Represents a seller who sells items to the player.
 */
public class Seller extends Person {

    private final String shopName;
    private final Item stock;
    private final int price;

    /**
     * Creates a seller without selling functionality.
     *
     * @param name the seller's name
     * @param description a description of the seller
     * @param shopName the name of the shop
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
     * Creates a seller who sells a particular item.
     *
     * @param name the seller's name
     * @param description a description of the seller
     * @param shopName the name of the shop
     * @param stock the item being sold
     * @param price the selling price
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
     * Returns the shop name.
     *
     * @return the shop name
     */
    public String getShopName() {
        return shopName;
    }

    /**
     * Handles a purchase from the seller.
     *
     * @param player the player making the purchase
     * @return a message describing the result
     */
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (stock == null) {
            return getName() + ": Welcome to " + shopName
                    + "! " + getDescription();
        }

        if (!player.spend(price)) {
            return getName() + ": You don't have enough money.";
        }

        player.getInventory().add(stock);

        return getName() + ": You bought " + stock.getName()
                + " for €" + price + ".";
    }

    /**
     * Returns the original welcome message.
     *
     * @return the interaction message
     */
    @Override
    public String interact() {
        return getName() + ": Welcome to " + shopName
                + "! " + getDescription();
    }
}
