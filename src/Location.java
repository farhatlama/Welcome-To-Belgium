
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a location in the game world.
 * A location contains items, people and exits to other locations.
 */
public class Location {

    private final String name;
    private final String description;
    private final String thought;
    private final Map<Direction, Exit> exits;
    private final List<Item> items;
    private final List<Person> people;

    /**
     * Creates a location with a name and description.
     *
     * @param name the name of the location
     * @param description the description of the location
     */
    public Location(String name, String description) {
        this(name, description, "I wonder what happens next...");
    }

    public Location(String name, String description, String thought) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Location name cannot be empty.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Location description cannot be empty.");
        }

        if (thought == null || thought.isBlank()) {
            throw new IllegalArgumentException("Location thought cannot be empty.");
        }

        this.name = name;
        this.description = description;
        this.thought = thought;

        this.exits = new EnumMap<>(Direction.class);
        this.items = new ArrayList<>();
        this.people = new ArrayList<>();
    }

    /**
     * Returns the location name.
     *
     * @return the name of the location
     */
    public String getName() {
        return name;
    }
    public String getThought() {
        return thought;
    }

    /**
     * Adds an exit to another location without an item requirement.
     *
     * @param direction the direction of the exit
     * @param destination the destination location
     */
    public void addExit(String direction, Location destination) {
        addExit(parseDirection(direction), destination, null, null);
    }

    /** Adds an exit using the game's direction enum. */
    public void addExit(Direction direction, Location destination) {
        addExit(direction, destination, null, null);
    }

    /**
     * Adds an exit to another location with an optional item requirement.
     *
     * @param direction the direction of the exit
     * @param destination the destination location
     * @param requiredItem the item required to use the exit
     */
    public void addExit(String direction, Location destination, String requiredItem) {
        addExit(parseDirection(direction), destination, requiredItem, null);
    }

    public void addExit(Direction direction, Location destination, String requiredItem) {
        addExit(direction, destination, requiredItem, null);
    }

    /**
     * Adds an exit to another location with an optional item requirement.
     *
     * @param direction the direction of the exit
     * @param destination the destination location
     * @param requiredItem the item required to use the exit, null if nothing is needed
     * @param lineName the train or metro line, or null for walking exits
     */
    public void addExit(
            Direction direction,
            Location destination,
            String requiredItem,
            String lineName
    ) {
        if (direction == null) {
            throw new IllegalArgumentException("Direction cannot be empty.");
        }

        if (destination == null) {
            throw new IllegalArgumentException("Destination cannot be null.");
        }

        exits.put(
                direction,
                new Exit(destination, requiredItem, lineName)
        );
    }

    /**
     * Returns the exit in the specified direction.
     *
     * @param direction the direction to check
     * @return the exit, or null if no exit exists
     */
    public Exit getExit(String direction) {
        if (direction == null || direction.isBlank()) {
            return null;
        }
        return getExit(Direction.fromString(direction.trim()));
    }

    public Exit getExit(Direction direction) {
        return direction == null ? null : exits.get(direction);
    }

    private Direction parseDirection(String direction) {
        if (direction == null || direction.isBlank()) {
            throw new IllegalArgumentException("Direction cannot be empty.");
        }
        Direction parsed = Direction.fromString(direction.trim());
        if (parsed == null) {
            throw new IllegalArgumentException("Unknown direction: " + direction);
        }
        return parsed;
    }

    /**
     * Adds an item to this location.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        items.add(item);
    }

    /**
     * Removes an item by name.
     *
     * @param name the name of the item
     * @return the removed item, or null if it was not found
     */
    public Item removeItem(String name) {

        if (name == null || name.isBlank()) {
            return null;
        }

        for (int index = 0; index < items.size(); index++) {

            if (items.get(index).getName().equalsIgnoreCase(name)) {
                return items.remove(index);
            }
        }

        return null;
    }

    /**
     * Returns the items present in this location.
     *
     * @return a copy of the items list
     */
    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Adds a person to this location.
     *
     * @param person the person to add
     */
    public void addPerson(Person person) {

        if (person == null) {
            throw new IllegalArgumentException("Person cannot be null.");
        }

        people.add(person);
    }

    /**
     * Returns the people present in this location.
     *
     * @return a copy of the people list
     */
    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    /**
     * Returns a description of this location,
     * including its items, people and available exits.
     *
     * @return the complete location description
     */
    public String describe() {

        StringBuilder result = new StringBuilder();

        result.append(name).append("\n");
        result.append(description).append("\n");

        result.append("\nItems here:\n");

        if (items.isEmpty()) {
            result.append("No items here.\n");
        } else {
            for (Item item : items) {
                result.append("- ")
                        .append(item.getName())
                        .append("\n");
            }
        }

        result.append("\nPeople here:\n");

        if (people.isEmpty()) {
            result.append("Nobody here.\n");
        } else {
            for (Person person : people) {
                result.append("- ")
                        .append(person.getName())
                        .append("\n");
            }
        }

        result.append("\nExits:\n");

        if (exits.isEmpty()) {
            result.append("No exits available.\n");
        } else {
            for (Direction direction : exits.keySet()) {
                result.append("- ")
                        .append(direction.name().toLowerCase())
                        .append("\n");
            }
        }

        return result.toString();
    }
}
