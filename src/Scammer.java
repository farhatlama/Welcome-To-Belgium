
/**
 * Represents a scammer who tries to trick the player into paying money.
 */
public class Scammer extends Person {

    private boolean offered;
    private boolean scammed;

    /**
     * Creates a scammer.
     *
     * @param name the scammer's name
     * @param description a description of the scammer
     */
    public Scammer(String name, String description) {
        super(name, description);
        offered = false;
        scammed = false;
    }

    /**
     * Interacts with the player.
     *
     * @param player the player interacting with the scammer
     * @return the scammer's response
     */
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (scammed) {
            return getName() + ": I already got your money!";
        }

        if (!offered) {
            offered = true;
            return getName() + ": I know a cheap studio! " +
                    "Just give me 50 euros for the key.";
        }

        if (player.spend(50)) {
            scammed = true;
            return getName() + ": Thanks for the 50 euros! " +
                    "You have been scammed.";
        }

        return getName() + ": You don't even have 50 euros!";
    }
}
