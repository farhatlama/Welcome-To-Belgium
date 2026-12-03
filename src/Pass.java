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
    public boolean allowsAccess(String destination) {
        return destination != null && access.equalsIgnoreCase(destination.trim());
    }
}
