
/**
 * Represents a helpful student who gives the player advice and a free coffee.
 */
public class Helper extends Person {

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
     * Interacts with the player and gives a hint and free coffee once.
     *
     * @param player the player interacting with the helper
     * @return the helper's response
     */
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (!given) {
            Consumable coffee = new Consumable(
                    "Coffee",
                    "A free coffee that restores 15 energy.",
                    15
            );

            player.getInventory().add(coffee);
            given = true;

            return getName() + ": " +
                    "The university international office can give you an attestation. " +
                    "The bank may accept it as proof. Here, have a free coffee!";
        }

        return getName() + ": " +
                "I already gave you my advice and coffee. Good luck!";
    }
}

