
public class HelperScammerChainTest {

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

    private static Person findPerson(WorldBuilder world, String name) {
        Location[] locations = {
                world.getNightShop(),
                world.getBrusselsCentral()
        };

        for (Location location : locations) {
            for (Person person : location.getPeople()) {
                if (person.getName().equalsIgnoreCase(name)) {
                    return person;
                }
            }
        }

        return null;
    }

    private static int countItem(Player player, String itemName) {
        int count = 0;

        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        System.out.println("=== HELPER AND SCAMMER CHAIN TEST ===");

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());
        world.giveStartingItems(player);

        Person foundHelper = findPerson(world, "Student");
        Person foundScammer = findPerson(world, "Kevin");

        check(foundHelper instanceof Helper, "Student Helper found");
        check(foundScammer instanceof Scammer, "Kevin found");

        if (!(foundHelper instanceof Helper)
                || !(foundScammer instanceof Scammer)) {
            System.out.println("Cannot continue: required NPC not found.");
            return;
        }

        Helper helper = (Helper) foundHelper;
        Scammer scammer = (Scammer) foundScammer;

        // TEST 1: First Helper Interaction
        System.out.println("\nTEST 1: First Helper Interaction");

        player.changeEnergy(-30);
        System.out.println("Energy before Coffee: " + player.getEnergy());
        System.out.println(helper.interact(player));

        check(countItem(player, "Coffee") == 1, "Coffee received");

        // TEST 2: Second Helper Interaction
        System.out.println("\nTEST 2: Second Helper Interaction");

        System.out.println(helper.interact(player));

        check(countItem(player, "Coffee") == 1,
                "No duplicate Coffee received");

        // TEST 3: Use Coffee
        System.out.println("\nTEST 3: Use Coffee");

        for (Item item : player.getInventory().getItems()) {
            if (item instanceof Consumable
                    && item.getName().equalsIgnoreCase("Coffee")) {
                ((Consumable) item).use(player);
                break;
            }
        }

        System.out.println("Energy after Coffee: " + player.getEnergy());

        check(player.getEnergy() == 85, "Coffee restores 15 energy");
        check(countItem(player, "Coffee") == 0,
                "Coffee removed after use");

        // TEST 4: Kevin's first interaction
        System.out.println("\nTEST 4: Kevin's First Interaction");

        System.out.println(scammer.interact(player));

        check(player.getMoney() == 100,
                "Kevin does not take money on first interaction");

        // TEST 5: Kevin's second interaction
        System.out.println("\nTEST 5: Kevin's Second Interaction");

        System.out.println(scammer.interact(player));

        check(player.getMoney() == 50,
                "Kevin takes exactly 50 euros");

        // TEST 6: Kevin's third interaction
        System.out.println("\nTEST 6: Kevin's Third Interaction");

        System.out.println(scammer.interact(player));

        check(player.getMoney() == 50,
                "Kevin cannot steal money again");

        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL HELPER AND SCAMMER TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED. CHECK THE OUTPUT.");
        }
    }
}
