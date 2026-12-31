
/**
 * Exercises player progression from arrival through reaching the lecture hall.
 */
public class CompleteGameplayTest {

    /** Creates a runner for this test class. */
    public CompleteGameplayTest() {
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String message) {
        if (condition) {
            System.out.println("PASSED: " + message);
            passed++;
        } else {
            System.out.println("FAILED: " + message);
            failed++;
        }
    }

    private static Person findPerson(Location location, String name) {
        for (Person person : location.getPeople()) {
            if (person.getName().equalsIgnoreCase(name)) {
                return person;
            }
        }
        return null;
    }

    private static boolean move(Player player, Direction direction) {
        Exit exit = player.getLocation().getExit(direction);

        if (exit == null) {
            System.out.println("Cannot move " + direction.name().toLowerCase()
                    + ": no exit.");
            return false;
        }

        if (!exit.canPass(player)) {
            System.out.println("Cannot move " + direction.name().toLowerCase()
                    + ": required item is " + exit.getRequiredItem());
            return false;
        }

        player.setLocation(exit.getDestination());
        player.changeEnergy(-3);

        System.out.println("Moved " + direction.name().toLowerCase() + " to "
                + player.getLocation().getName());

        return true;
    }

    private static boolean hasItem(Player player, String name) {
        return player.getInventory().has(name);
    }

    private static Seller findSeller(Location location, String name) {
        Person person = findPerson(location, name);

        if (person instanceof Seller) {
            return (Seller) person;
        }

        return null;
    }

    private static void finish() {
        System.out.println("\n========== FINAL RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("COMPLETE GAMEPLAY TEST PASSED!");
        } else {
            System.out.println("GAMEPLAY TEST FAILED.");
        }
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     COMPLETE GAMEPLAY TEST");
        System.out.println("==================================");

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());

        world.giveStartingItems(player);

        System.out.println("\nSTARTING GAME");
        System.out.println("Location: " + player.getLocation().getName());
        System.out.println("Money: EUR " + player.getMoney());
        System.out.println("Energy: " + player.getEnergy());

        check(hasItem(player, "Passport"), "Passport available");
        check(hasItem(player, "Acceptance Letter"),
                "Acceptance Letter available");

        // 1. Collect Suitcase
        System.out.println("\n--- 1. COLLECT SUITCASE ---");

        if (!move(player, Direction.EAST)) {
            finish();
            return;
        }

        Person baggageClerk =
                findPerson(world.getBaggageDesk(), "Baggage Clerk");

        check(baggageClerk instanceof Official, "Baggage Clerk found");

        if (!(baggageClerk instanceof Official)) {
            finish();
            return;
        }

        System.out.println(baggageClerk.interact(player));

        check(hasItem(player, "Suitcase"), "Suitcase received");

        // 2. Buy Train Ticket
        System.out.println("\n--- 2. BUY TRAIN TICKET ---");

        if (!move(player, Direction.WEST) || !move(player, Direction.SOUTH)) {
            finish();
            return;
        }

        Seller airportSeller = findSeller(
                world.getAirportPlatform(),
                "Airport Ticket Machine"
        );

        check(airportSeller != null, "Airport Ticket Machine found");

        if (airportSeller == null) {
            finish();
            return;
        }

        System.out.println(airportSeller.buy(player));

        check(hasItem(player, "Train Ticket"), "Train Ticket purchased");
        check(player.getMoney() == 90, "Money is EUR 90");

        // 3. Buy MOBIB
        System.out.println("\n--- 3. BUY MOBIB ---");

        if (!move(player, Direction.SOUTH) || !move(player, Direction.SOUTH)) {
            finish();
            return;
        }

        Seller metroSeller = findSeller(
                world.getMetroStation(),
                "Metro Ticket Machine"
        );

        check(metroSeller != null, "Metro Ticket Machine found");

        if (metroSeller == null) {
            finish();
            return;
        }

        System.out.println(metroSeller.buy(player));

        check(hasItem(player, "MOBIB"), "MOBIB purchased");
        check(player.getMoney() == 75, "Money is EUR 75");

        // 4. Get Attestation
        System.out.println("\n--- 4. GET ATTESTATION ---");

        if (!move(player, Direction.SOUTH)) {
            finish();
            return;
        }

        Person internationalOfficer =
                findPerson(world.getCampus(), "International Officer");

        check(internationalOfficer instanceof Official,
                "International Officer found");

        if (!(internationalOfficer instanceof Official)) {
            finish();
            return;
        }

        System.out.println(internationalOfficer.interact(player));

        check(hasItem(player, "Attestation"), "Attestation received");
        check(!hasItem(player, "Acceptance Letter"),
                "Acceptance Letter exchanged");

        // 5. Get Bank Card
        System.out.println("\n--- 5. GET BANK CARD ---");

        if (!move(player, Direction.NORTH)
                || !move(player, Direction.NORTH)
                || !move(player, Direction.EAST)) {
            finish();
            return;
        }

        Person banker = findPerson(world.getBank(), "Banker");

        check(banker instanceof Official, "Banker found");

        if (!(banker instanceof Official)) {
            finish();
            return;
        }

        System.out.println(banker.interact(player));

        check(hasItem(player, "Bank Card"), "Bank Card received");
        check(!hasItem(player, "Attestation"), "Attestation exchanged");

        // 6. Get Rental Contract
        System.out.println("\n--- 6. GET RENTAL CONTRACT ---");

        if (!move(player, Direction.WEST)
                || !move(player, Direction.SOUTH)
                || !move(player, Direction.EAST)) {
            finish();
            return;
        }

        Person landlady = findPerson(world.getStudentFlat(), "Landlady");

        check(landlady instanceof Official, "Landlady found");

        if (!(landlady instanceof Official)) {
            finish();
            return;
        }

        System.out.println(landlady.interact(player));

        check(hasItem(player, "Rental Contract"),
                "Rental Contract received");
        check(!hasItem(player, "Bank Card"), "Bank Card exchanged");

        // 7. Get Residence Card
        System.out.println("\n--- 7. GET RESIDENCE CARD ---");

        if (!move(player, Direction.WEST)
                || !move(player, Direction.NORTH)
                || !move(player, Direction.NORTH)) {
            finish();
            return;
        }

        Person communeClerk =
                findPerson(world.getCommuneOffice(), "Commune Clerk");

        check(communeClerk instanceof Official, "Commune Clerk found");

        if (!(communeClerk instanceof Official)) {
            finish();
            return;
        }

        System.out.println(communeClerk.interact(player));

        check(hasItem(player, "Residence Card"),
                "Residence Card received");
        check(!hasItem(player, "Rental Contract"),
                "Rental Contract exchanged");

        // 8. Reach Lecture Hall
        System.out.println("\n--- 8. REACH LECTURE HALL ---");

        if (!move(player, Direction.SOUTH)
                || !move(player, Direction.SOUTH)
                || !move(player, Direction.SOUTH)
                || !move(player, Direction.EAST)) {
            finish();
            return;
        }

        check(player.getLocation().equals(world.getGoalLocation()),
                "Player reached Lecture Hall");

        check(hasItem(player, "Residence Card"),
                "Residence Card retained at the goal");

        check(player.getEnergy() > 0, "Player still has energy");
        check(player.getMoney() > 0, "Player still has money");

        System.out.println("\nFINAL PLAYER STATUS");
        System.out.println("Location: " + player.getLocation().getName());
        System.out.println("Money: EUR " + player.getMoney());
        System.out.println("Energy: " + player.getEnergy());
        System.out.println("Moves in this test: 14");
        System.out.println(player.getInventory().describe());

        finish();
    }
}
