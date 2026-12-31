
/**
 * Represents a helpful student who gives the player advice and a free coffee.
 */
public class Helper extends Person {

    /** Energy restored by the coffee offered by the helper. */
    private static final int COFFEE_ENERGY_RESTORE = 15;

    /** Tracks whether the coffee has already been given. */
    private boolean given;

    /**
     * Creates a helper.
     *
     * @param name the student's name
     * @param description a description of the student
     */
    public Helper(String name, String description) {
        super(name, description);
        this.given = false;
    }

    /**
     * Interacts with the player and gives advice every time.
     * Free coffee is given only once.
     *
     * @param player the player interacting with the helper
     * @return the helper's response
     */
    @Override
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        String advice = getName() + ": The university international office "
                + "can give you an attestation. The bank may accept it as proof.";

        if (!given) {
            Consumable coffee = new Consumable(
                    "Coffee",
                    "A free coffee that restores "
                            + COFFEE_ENERGY_RESTORE + " energy.",
                    COFFEE_ENERGY_RESTORE
            );

            player.getInventory().add(coffee);
            given = true;

            return advice + " Here, have a free coffee!";
        }

        return advice + " Good luck!";
    }
}
