
/**
 * Checks train ticket, MOBIB, and waffle purchases with travel reserves.
 */
public class SellerChainTest {

    /** Creates a runner for this test class. */
    public SellerChainTest() {
    }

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

    private static long countItem(Player player, String itemName) {
        return player.getInventory().getItems().stream()
                .filter(item -> item.getName().equalsIgnoreCase(itemName))
                .count();
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());

        world.giveStartingItems(player);

        System.out.println("=== SELLER CHAIN TEST ===");
        System.out.println("Starting money: EUR " + player.getMoney());

        // TEST 1: Airport Ticket Machine
        Seller airportMachine = findSeller(
                world.getAirportPlatform(),
                "Airport Ticket Machine"
        );

        System.out.println("\nTEST 1: Buy Train Ticket");
        System.out.println(airportMachine.interact(player));
        System.out.println(airportMachine.buy(player));

        check("Train Ticket received",
                player.getInventory().has("Train Ticket"));

        check("Money reduced to EUR 90",
                player.getMoney() == 90);

        // TEST 2: Metro Ticket Machine
        Seller metroMachine = findSeller(
                world.getMetroStation(),
                "Metro Ticket Machine"
        );

        System.out.println("\nTEST 2: Buy MOBIB");
        System.out.println(metroMachine.interact(player));
        System.out.println(metroMachine.buy(player));

        check("MOBIB received",
                player.getInventory().has("MOBIB"));

        check("Money reduced to EUR 75",
                player.getMoney() == 75);

        // TEST 3: Night Shop
        Seller shopOwner = findSeller(
                world.getNightShop(),
                "Shop Owner"
        );

        System.out.println("\nTEST 3: Buy Waffle");
        System.out.println(shopOwner.interact(player));
        System.out.println(shopOwner.buy(player));

        check("Waffle received",
                player.getInventory().has("Waffle"));

        check("Money reduced to EUR 71",
                player.getMoney() == 71);

        // TEST 4: Insufficient money
        System.out.println("\nTEST 4: Insufficient money");

        player.spend(68);

        System.out.println("Money before purchase: EUR "
                + player.getMoney());

        System.out.println(shopOwner.buy(player));

        check("Money remains EUR 3",
                player.getMoney() == 3);

        check("No second Waffle received",
                countItem(player, "Waffle") == 1);

        WorldBuilder reserveWorld = new WorldBuilder();
        Player reservePlayer = new Player(reserveWorld.getStartLocation());
        reserveWorld.giveStartingItems(reservePlayer);
        Seller reserveTrainSeller = findSeller(
                reserveWorld.getAirportPlatform(), "Airport Ticket Machine");
        Seller reserveWaffleSeller = findSeller(
                reserveWorld.getNightShop(), "Shop Owner");

        reserveTrainSeller.buy(reservePlayer);
        reservePlayer.spend(74);
        String reserveMessage = reserveWaffleSeller.buy(reservePlayer);
        check("Affordable waffle explains the MOBIB reserve",
                reserveMessage.contains("keep money for your MOBIB"));
        check("Reserve-blocked purchase leaves money unchanged",
                reservePlayer.getMoney() == 16);

        // Final inventory
        System.out.println("\n=== FINAL INVENTORY ===");
        System.out.println(player.getInventory().describe());

        // Final results
        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL SELLER CHAIN TESTS PASSED!");
        } else {
            System.out.println("SOME SELLER CHAIN TESTS FAILED.");
        }
    }
}
