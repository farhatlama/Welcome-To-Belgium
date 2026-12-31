
/**
 * Exercises inventory and item edge cases, including lookup and copy behavior.
 */
public class InventoryItemEdgeCaseTest {

    /** Creates a runner for this test class. */
    public InventoryItemEdgeCaseTest() {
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

    private static void checkThrows(
            String description,
            Runnable action
    ) {
        try {
            action.run();
            check(description, false);
        } catch (IllegalArgumentException e) {
            check(description, true);
        }
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" INVENTORY AND ITEM EDGE CASE TEST");
        System.out.println("==================================");

        Location location = new Location("Airport", "Airport area.");
        Player player = new Player(location);

        Inventory inventory = player.getInventory();

        // 1. Empty inventory
        System.out.println("\n--- 1. EMPTY INVENTORY ---");

        check("New inventory is empty",
                inventory.getItems().isEmpty());

        check("Empty inventory has correct description",
                inventory.describe().equals(
                        "You're not carrying anything."));

        // 2. Adding items
        System.out.println("\n--- 2. ADDING ITEMS ---");

        Item passport = new Document(
                "Passport", "Official identification document.");

        Item ticket = new Pass(
                "Train Ticket", "Ticket for the train.", "Brussels Central");

        inventory.add(passport);
        inventory.add(ticket);

        check("Passport added", inventory.has("Passport"));
        check("Ticket added", inventory.has("Train Ticket"));
        check("Inventory contains two items",
                inventory.getItems().size() == 2);

        // 3. Case-insensitive lookup
        System.out.println("\n--- 3. CASE-INSENSITIVE LOOKUP ---");

        check("Lowercase lookup works",
                inventory.has("passport"));

        check("Uppercase lookup works",
                inventory.has("TRAIN TICKET"));

        check("Missing item returns false",
                !inventory.has("Coffee"));

        // 4. Duplicate items
        System.out.println("\n--- 4. DUPLICATE ITEMS ---");

        inventory.add(new Consumable(
                "Coffee", "Hot coffee.", 15));

        inventory.add(new Consumable(
                "Coffee", "Another coffee.", 15));

        long coffeeCount = inventory.getItems().stream()
                .filter(item ->
                        item.getName().equalsIgnoreCase("Coffee"))
                .count();

        check("Duplicate items can be stored",
                coffeeCount == 2);

        // 5. Removing items
        System.out.println("\n--- 5. REMOVING ITEMS ---");

        Item removed = inventory.remove("passport");

        check("Item removed successfully",
                removed != null);

        check("Removed item is Passport",
                removed != null
                        && removed.getName().equals("Passport"));

        check("Passport no longer exists",
                !inventory.has("Passport"));

        check("Removing missing item returns null",
                inventory.remove("Missing") == null);

        check("Removing null returns null",
                inventory.remove(null) == null);

        // 6. Defensive copy
        System.out.println("\n--- 6. INVENTORY LIST COPY ---");

        int originalSize = inventory.getItems().size();

        inventory.getItems().clear();

        check("External list changes do not affect inventory",
                inventory.getItems().size() == originalSize);

        // 7. Null item
        System.out.println("\n--- 7. NULL ITEM ---");

        checkThrows("Adding null item is rejected",
                () -> inventory.add(null));

        // 8. Item validation
        System.out.println("\n--- 8. ITEM CONSTRUCTOR VALIDATION ---");

        checkThrows("Null item name rejected",
                () -> new Document(null, "Description"));

        checkThrows("Blank item name rejected",
                () -> new Document(" ", "Description"));

        checkThrows("Null description rejected",
                () -> new Document("Item", null));

        checkThrows("Blank description rejected",
                () -> new Document("Item", " "));

        // 9. Item copying
        System.out.println("\n--- 9. ITEM COPYING ---");

        Item original = new Consumable("Map", "A city map.", 1);
        Item copied = original.copy();

        check("Copied item has same name",
                copied.getName().equals(original.getName()));

        check("Copied item has same description",
                copied.getDescription().equals(
                        original.getDescription()));

        check("Copied item is a different object",
                copied != original);

        // 10. Document
        System.out.println("\n--- 10. DOCUMENT ---");

        Document flyer = new Document(
                "Flyer",
                "A suspicious advertisement from Kevin.");

        check("Document read returns its information",
                flyer.read().contains("suspicious advertisement"));

        check("Document use returns its information",
                flyer.use(player).equals(flyer.read()));

        check("Document copy retains its type",
                flyer.copy() instanceof Document);

        checkThrows("Document use rejects null player",
                () -> flyer.use(null));

        // 11. Consumable
        System.out.println("\n--- 11. CONSUMABLE ---");

        // Use a separate player to avoid previous test items.
        Player coffeePlayer = new Player(location);
        Inventory coffeeInventory = coffeePlayer.getInventory();

        Consumable coffee = new Consumable(
                "Coffee", "A cup of coffee.", 15);

        coffeeInventory.add(coffee);

        // Reduce energy so that coffee can restore it.
        coffeePlayer.changeEnergy(-30);

        int energyBefore = coffeePlayer.getEnergy();

        String coffeeMessage = coffee.use(coffeePlayer);

        check("Coffee restores energy",
                coffeePlayer.getEnergy() == energyBefore + 15);

        check("Coffee is removed from inventory",
                !coffeeInventory.has("Coffee"));

        check("Coffee use returns a message",
                coffeeMessage.contains("restored 15 energy"));

        check("Consumable copy retains its type",
                coffee.copy() instanceof Consumable);

        check("Consumable copy preserves energy value",
                coffee.copy().getEnergyRestore() == 15);

        checkThrows("Zero energy restoration rejected",
                () -> new Consumable("Bad Coffee", "Test.", 0));

        checkThrows("Negative energy restoration rejected",
                () -> new Consumable("Bad Coffee", "Test.", -5));

        checkThrows("Consumable use rejects null player",
                () -> coffee.use(null));


        // 12. Energy maximum
        System.out.println("\n--- 12. ENERGY LIMIT ---");

        player.changeEnergy(1000);

        check("Energy cannot exceed 100",
                player.getEnergy() == 100);

        // 13. Pass
        System.out.println("\n--- 13. PASS ---");

        Pass trainTicket = new Pass(
                "Train Ticket",
                "Ticket for train travel.",
                "Brussels Central");

        check("Correct destination is allowed",
                trainTicket.allowsAccess("Brussels Central"));

        check("Access comparison ignores case",
                trainTicket.allowsAccess("BRUSSELS CENTRAL"));

        check("Access comparison ignores surrounding spaces",
                trainTicket.allowsAccess(" Brussels Central "));

        check("Wrong destination is rejected",
                !trainTicket.allowsAccess("Antwerp"));

        check("Null destination is rejected",
                !trainTicket.allowsAccess(null));

        check("Pass copy preserves access",
                trainTicket.copy().allowsAccess("Brussels Central"));

        check("Pass copy is a different object",
                trainTicket.copy() != trainTicket);

        checkThrows("Pass use rejects null player",
                () -> trainTicket.use(null));

        // Final results
        System.out.println("\n==================================");
        System.out.println("FINAL TEST RESULTS");
        System.out.println("==================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL INVENTORY AND ITEM TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS NEED ATTENTION.");
        }
    }
}
