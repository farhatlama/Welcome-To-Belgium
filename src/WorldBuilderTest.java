
public class WorldBuilderTest {

    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();

        Player player = new Player(world.getStartLocation());

        System.out.println("=== TEST 1: First call ===");

        world.giveStartingItems(player);

        System.out.println(player.getInventory().describe());

        boolean firstCallCorrect =
                player.getInventory().has("Passport")
                        && player.getInventory().has("Acceptance Letter");

        System.out.println("First call: "
                + (firstCallCorrect ? "PASSED" : "FAILED"));

        System.out.println("\n=== TEST 2: Second call ===");

        world.giveStartingItems(player);

        System.out.println(player.getInventory().describe());

        System.out.println("\n=== TEST 3: Check duplicate items ===");

        int passportCount = 0;
        int acceptanceCount = 0;

        for (Item item : player.getInventory().getItems()) {

            if (item.getName().equalsIgnoreCase("Passport")) {
                passportCount++;
            }

            if (item.getName().equalsIgnoreCase("Acceptance Letter")) {
                acceptanceCount++;
            }
        }

        System.out.println("Passport count: " + passportCount);
        System.out.println("Acceptance Letter count: " + acceptanceCount);

        if (passportCount == 1 && acceptanceCount == 1) {
            System.out.println("Duplicate test: PASSED");
        } else {
            System.out.println("Duplicate test: FAILED");
        }

        System.out.println("\n=== FINAL RESULTS ===");

        System.out.println("Starting items correctly given: "
                + firstCallCorrect);
    }
}
