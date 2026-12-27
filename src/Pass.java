
/**
 * Represents a pass that allows the player to access a particular area.
 */
public class Pass extends Item {

    /** The destination or service this pass provides access to. */
    private final String access;

    /**
     * Creates a pass.
     *
     * @param name the pass name
     * @param description the pass description
     * @param access the destination or service it provides access to
     */
    public Pass(String name, String description, String access) {
        super(name, description);

        if (access == null || access.isBlank()) {
            throw new IllegalArgumentException("Access cannot be empty.");
        }

        this.access = access;
    }

    /**
     * Returns the access provided by this pass.
     *
     * @return the destination or service
     */
    public String getAccess() {
        return access;
    }

    /**
     * Checks whether this pass grants access to the given destination.
     *
     * @param destination the destination to check
     * @return true if the destination matches, otherwise false
     */
    @Override
    public boolean allowsAccess(String destination) {
        return destination != null
                && access.equalsIgnoreCase(destination.trim());
    }

    /**
     * Describes the access provided by this pass.
     *
     * @param player the player using the pass
     * @return a message describing the pass
     */
    @Override
    public String use(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        return "This pass provides access to " + access + ".";
    }

    /**
     * Creates a copy of this pass.
     *
     * @return a new pass with the same properties
     */
    @Override
    public Pass copy() {
        return new Pass(getName(), getDescription(), access);
    }

    /**
     * Keeps access passes in the inventory so dropping one cannot block progress.
     *
     * @return false because access passes are required for travel
     */
    @Override
    public boolean canDrop() {
        return false;
    }
}
