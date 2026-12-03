
public class SellerChainTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String description, boolean condition) {
        if (condition) {
            System.out.println("PASSED: " + description);
            passed++;
        } else {
            System.out.println("FAILED: " + description);
            failed++;
        }
    }

    private static Seller findSeller(Location location, String name) {
        for (Person person : location.getPeople()) {
            if (person instanceof Seller
                    && person.getName().equalsIgnoreCase(name)) {
                return (Seller) person;
            }
        }

        throw new IllegalStateException(name + " not found.");
    }

    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());

        world.giveStartingItems(player);

        System.out.println("=== SELLER CHAIN TEST ===");
        System.out.println("Starting money: €" + player.getMoney());

        // TEST 1: Airport Ticket Machine
        Seller airportMachine = findSeller(
                world.getAirportPlatform(),
                "Airport Ticket Machine"
        );

        System.out.println("\nTEST 1: Buy Train Ticket");
        System.out.println(airportMachine.interact(player));

        check("Train Ticket received",
                player.getInventory().has("Train Ticket"));

        check("Money reduced to €90",
                player.getMoney() == 90);

        // TEST 2: Metro Ticket Machine
        Seller metroMachine = findSeller(
                world.getMetroStation(),
                "Metro Ticket Machine"
        );

        System.out.println("\nTEST 2: Buy MOBIB");
        System.out.println(metroMachine.interact(player));

        check("MOBIB received",
                player.getInventory().has("MOBIB"));

        check("Money reduced to €75",
                player.getMoney() == 75);

        // TEST 3: Night Shop
        Seller shopOwner = findSeller(
                world.getNightShop(),
                "Shop Owner"
        );

        System.out.println("\nTEST 3: Buy Waffle");
        System.out.println(shopOwner.interact(player));

        check("Waffle received",
                player.getInventory().has("Waffle"));

        check("Money reduced to €71",
                player.getMoney() == 71);

        // TEST 4: Insufficient money
        System.out.println("\nTEST 4: Insufficient money");

        player.spend(68);

        System.out.println("Money before purchase: €"
                + player.getMoney());

        System.out.println(shopOwner.interact(player));

        check("Purchase rejected",
                player.getMoney() == 3);

        check("No second Waffle received",
                player.getInventory().getItems().stream()
                        .filter(item ->
                                item.getName().equalsIgnoreCase("Waffle"))
                        .count() == 1);

        System.out.println("\n=== FINAL INVENTORY ===");
        System.out.println(player.getInventory().describe());

        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL SELLER CHAIN TESTS PASSED!");
        }
    }
}
