
/**
 * Represents a person that the player can interact with.
 */
public abstract class Person {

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
     * Defines how this person interacts with the player.
     *
     * @param player the player interacting with this person
     * @return the interaction response
     */
    public abstract String interact(Player player);
}
