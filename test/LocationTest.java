
/**
 * Exercises location contents and direction-based exits.
 */
public class LocationTest {

    /** Creates a runner for this test class. */
    public LocationTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        Location airport = new Location("Airport", "International airport");
        Location station = new Location("Station", "Train station");

        Item passport = new Document("Passport", "Travel document");

        // TEST 1: Get location name
        System.out.println("TEST 1: " + airport.getName());

        // TEST 2: Add an item
        airport.addItem(passport);
        System.out.println("\nTEST 2: " + airport.describe());

        // TEST 3: Remove an item
        Item removed = airport.removeItem("passport");
        System.out.println("\nTEST 3: " + removed.getName());

        // TEST 4: Search for nonexistent item
        System.out.println("\nTEST 4: " + airport.removeItem("Laptop"));

        // TEST 5: Add normal exit
        airport.addExit(Direction.NORTH, station);
        System.out.println("\nTEST 5: " +
                (airport.getExit(Direction.NORTH) != null));

        // TEST 6: Direction enum lookup
        System.out.println("\nTEST 6: " +
                (airport.getExit(Direction.NORTH) != null));

        // TEST 7: Missing direction
        System.out.println("\nTEST 7: " +
                (airport.getExit(Direction.SOUTH) == null));

        // TEST 8: Null item
        try {
            airport.addItem(null);
            System.out.println("\nTEST 8: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("\nTEST 8: PASSED");
        }

        // TEST 9: Null direction
        System.out.println("\nTEST 9: " +
                (airport.getExit(null) == null));
    }
}

