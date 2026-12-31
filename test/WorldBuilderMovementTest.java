
/**
 * Checks movement and item requirements across the built world.
 */
public class WorldBuilderMovementTest {

    /** Creates a runner for this test class. */
    public WorldBuilderMovementTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());

        System.out.println("Starting location: "
                + player.getLocation().getName());

        // Test 1: Arrivals Hall to Airport Platform
        System.out.println("\n--- Test 1: Suitcase requirement ---");

        Exit airportExit = player.getLocation().getExit(Direction.SOUTH);

        System.out.println("Without Suitcase: " + airportExit.canPass(player));

        player.getInventory().add(
                new Document("Suitcase", "A travel suitcase.")
        );

        System.out.println("With Suitcase: " + airportExit.canPass(player));

        if (airportExit.canPass(player)) {
            player.setLocation(airportExit.getDestination());
        }

        System.out.println("Current location: "
                + player.getLocation().getName());

        // Test 2: Airport Platform to Brussels Central
        System.out.println("\n--- Test 2: Train Ticket requirement ---");

        Exit trainExit = player.getLocation().getExit(Direction.SOUTH);

        System.out.println("Without Train Ticket: " + trainExit.canPass(player));

        player.getInventory().add(
                new Pass("Train Ticket", "A train ticket.", "Brussels Central")
        );

        System.out.println("With Train Ticket: " + trainExit.canPass(player));

        if (trainExit.canPass(player)) {
            player.setLocation(trainExit.getDestination());
        }

        System.out.println("Current location: "
                + player.getLocation().getName());

        // Test 3: Brussels Central to Metro Station
        System.out.println("\n--- Test 3: Walking to Metro Station ---");

        Exit centralExit = player.getLocation().getExit(Direction.SOUTH);

        if (centralExit.canPass(player)) {
            player.setLocation(centralExit.getDestination());
        }

        System.out.println("Current location: "
                + player.getLocation().getName());

        // Test 4: Metro Station to Campus
        System.out.println("\n--- Test 4: MOBIB requirement ---");

        Exit campusExit = player.getLocation().getExit(Direction.SOUTH);

        System.out.println("Without MOBIB: " + campusExit.canPass(player));

        player.getInventory().add(
                new Pass("MOBIB", "A public transport pass.", "Metro")
        );

        System.out.println("With MOBIB: " + campusExit.canPass(player));

        if (campusExit.canPass(player)) {
            player.setLocation(campusExit.getDestination());
        }

        System.out.println("Current location: "
                + player.getLocation().getName());

        // Test 5: Campus to Lecture Hall
        System.out.println("\n--- Test 5: Residence Card requirement ---");

        Exit lectureExit = player.getLocation().getExit(Direction.EAST);

        System.out.println("Without Residence Card: "
                + lectureExit.canPass(player));

        player.getInventory().add(
                new Document("Residence Card", "A residence card.")
        );

        System.out.println("With Residence Card: "
                + lectureExit.canPass(player));

        if (lectureExit.canPass(player)) {
            player.setLocation(lectureExit.getDestination());
        }

        System.out.println("Final location: "
                + player.getLocation().getName());

        System.out.println("\nMovement test completed!");
    }
}
