
/**
 * Represents a scammer who tries to trick the player into paying money.
 */
public class Scammer extends Person {

    /** Amount of money requested by the scammer. */
    private static final int SCAM_AMOUNT = 50;

    /** Whether the scammer has already made the offer. */
    private boolean offered;

    /** Whether the player has already paid the scammer. */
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
    @Override
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        if (scammed) {
            return getName() + ": I already got your money!";
        }

        if (!offered) {
            offered = true;
            return getName() + ": I know a cheap studio! "
                    + "Just give me " + SCAM_AMOUNT + " euros for the key.";
        }

        if (player.spend(SCAM_AMOUNT)) {
            scammed = true;
            return getName() + ": Thanks for the " + SCAM_AMOUNT + " euros! "
                    + "You have been scammed.";
        }

        if (player.getMoney() < SCAM_AMOUNT) {
            return getName() + ": You don't even have "
                    + SCAM_AMOUNT + " euros!";
        }

        return getName() + ": You need to keep money for your "
                + player.getReservedItemName() + ".";
    }
}
