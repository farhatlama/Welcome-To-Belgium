
/**
 * Represents an important document that the player can collect.
 */
public class Document extends Item {

    /**
     * Creates a document with a name and description.
     *
     * @param name the document name
     * @param description information about the document
     */
    public Document(String name, String description) {
        super(name, description);
    }

    /**
     * Returns the document information.
     *
     * @return the document name and description
     */
    public String read() {
        return getName() + ": " + getDescription();
    }

    /**
     * Describes how this document can be used.
     *
     * @param player the player using the document
     * @return a message explaining how to read the document
     */
    @Override
    public String use(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        return read();
    }

    /**
     * Creates a copy of this document.
     *
     * @return a new document with the same properties
     */
    @Override
    public Document copy() {
        return new Document(getName(), getDescription());
    }
    @Override
    public boolean canDrop() {
        return false;
    }
}
