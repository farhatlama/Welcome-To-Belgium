
/**
 * Represents a person that the player can interact with.
 */
public class Person {

    /** The person's name. */
    private final String name;

    /** A description of the person. */
    private final String description;

    /**
     * Creates a person with a name and description.
     *
     * @param name the person's name
     * @param description the person's description
     */
    public Person(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Person name cannot be empty.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Person description cannot be empty.");
        }

        this.name = name;
        this.description = description;
    }

    /**
     * Returns the person's name.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's description.
     *
     * @return the person's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns a basic description of the person.
     *
     * @return the person's name and description
     */
    public String interact() {
        return name + ": " + description;
    }
    public String interact(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        return interact();
    }
}
