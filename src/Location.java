
import java.util.*;
import java.util.EnumMap;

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
     * @param dir the direction of the exit
     * @param loc the destination location
     */
    public void addExit(Direction dir, Location loc) {
        addExit(dir, loc, null);
    }

    /**
     * Adds an exit to another location with an optional item requirement.
     *
     * @param dir the direction of the exit
     * @param loc the destination location
     * @param requiredItem the item required to use the exit
     */
    public void addExit(Direction dir, Location loc, String requiredItem) {
        addExit(dir, loc, requiredItem, null);
    }

    /**
     * Adds an exit to another location with an optional item requirement.
     *
     * @param dir the direction of the exit
     * @param loc the destination location
     * @param requiredItem the item required to use the exit, null if nothing is needed
     * @param lineName the train or metro line, or null for walking exits
     */
    public void addExit(Direction dir, Location loc, String requiredItem, String lineName) {

        if (dir == null) {
            throw new IllegalArgumentException("Direction cannot be empty.");
        }

        if (loc == null) {
            throw new IllegalArgumentException("Destination cannot be null.");
        }

        exits.put(
                dir, new Exit(loc, requiredItem,  lineName)
        );
    }

    /**
     * Returns the exit in the specified direction.
     *
     * @param dir the direction to check
     * @return the exit, or null if no exit exists
     */
    public Exit getExit(Direction dir) {
        return exits.get(dir);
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

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getName().equalsIgnoreCase(name)) {
                return items.remove(i);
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
