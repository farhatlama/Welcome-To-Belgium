
public class OfficialExchangeChainTest {

    private static int passed = 0;
    private static int failed = 0;

    private static Person findPerson(Location location, String name) {

        for (Person person : location.getPeople()) {
            if (person.getName().equalsIgnoreCase(name)) {
                return person;
            }
        }

        throw new IllegalStateException(
                name + " not found in " + location.getName()
        );
    }

    private static void check(String description, boolean condition) {

        if (condition) {
            System.out.println("PASSED: " + description);
            passed++;
        } else {
            System.out.println("FAILED: " + description);
            failed++;
        }
    }

    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();

        Player player = new Player(world.getStartLocation());

        world.giveStartingItems(player);

        System.out.println("=== OFFICIAL EXCHANGE CHAIN TEST ===");

        // TEST 1: Baggage Clerk
        Official baggageClerk = (Official) findPerson(
                world.getBaggageDesk(), "Baggage Clerk"
        );

        System.out.println("\nTEST 1: Baggage Clerk");
        System.out.println(baggageClerk.interact(player));

        check("Passport exchanged for Suitcase",
                !player.getInventory().has("Passport")
                        && player.getInventory().has("Suitcase"));

        // TEST 2: International Officer
        Official internationalOfficer = (Official) findPerson(
                world.getCampus(), "International Officer"
        );

        System.out.println("\nTEST 2: International Officer");
        System.out.println(internationalOfficer.interact(player));

        check("Acceptance Letter exchanged for Attestation",
                !player.getInventory().has("Acceptance Letter")
                        && player.getInventory().has("Attestation"));

        // TEST 3: Banker
        Official banker = (Official) findPerson(
                world.getBank(), "Banker"
        );

        System.out.println("\nTEST 3: Banker");
        System.out.println(banker.interact(player));

        check("Attestation exchanged for Bank Card",
                !player.getInventory().has("Attestation")
                        && player.getInventory().has("Bank Card"));

        // TEST 4: Landlady
        Official landlady = (Official) findPerson(
                world.getStudentFlat(), "Landlady"
        );

        System.out.println("\nTEST 4: Landlady");
        System.out.println(landlady.interact(player));

        check("Bank Card exchanged for Rental Contract",
                !player.getInventory().has("Bank Card")
                        && player.getInventory().has("Rental Contract"));

        // TEST 5: Commune Clerk
        Official communeClerk = (Official) findPerson(
                world.getCommuneOffice(), "Commune Clerk"
        );

        System.out.println("\nTEST 5: Commune Clerk");
        System.out.println(communeClerk.interact(player));

        check("Rental Contract exchanged for Residence Card",
                !player.getInventory().has("Rental Contract")
                        && player.getInventory().has("Residence Card"));

        // FINAL INVENTORY
        System.out.println("\n=== FINAL INVENTORY ===");
        System.out.println(player.getInventory().describe());

        check("Suitcase retained",
                player.getInventory().has("Suitcase"));

        check("Residence Card obtained",
                player.getInventory().has("Residence Card"));

        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL OFFICIAL EXCHANGE TESTS PASSED!");
        }
    }
}
