
/**
 * Represents an item that the player can consume to restore energy.
 * Examples include coffee and waffles.
 */
public class Consumable extends Item {

    /** Amount of energy restored when this item is used. */
    private final int energyRestore;

    /**
     * Creates a consumable item.
     *
     * @param name the name of the consumable
     * @param description its description
     * @param energyRestore the amount of energy it restores
     */
    public Consumable(String name, String description, int energyRestore) {
        super(name, description);

        if (energyRestore <= 0) {
            throw new IllegalArgumentException("Energy restoration must be positive.");
        }

        this.energyRestore = energyRestore;
    }

    /**
     * Returns the amount of energy this item restores.
     *
     * @return the energy restoration value
     */
    public int getEnergyRestore() {
        return energyRestore;
    }

    /**
     * Uses this consumable to restore the player's energy.
     *
     * @param player the player using the consumable
     */
    public void use(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        player.changeEnergy(energyRestore);

        // Remove the consumable after using it
        player.getInventory().remove(getName());
    }

}

