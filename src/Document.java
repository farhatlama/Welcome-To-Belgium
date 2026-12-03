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
}