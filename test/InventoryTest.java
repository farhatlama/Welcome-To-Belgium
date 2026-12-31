/**
 * Exercises adding, finding, describing, and removing inventory items.
 */
public class InventoryTest {

    /** Creates a runner for this test class. */
    public InventoryTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        Item passport = new Document("Passport", "Travel document");
        Item ticket = new Pass("Ticket", "Train ticket", "Brussels Central");

        // Test 1: Empty inventory
        System.out.println("TEST 1: " + inventory.describe());

        // Test 2: Add items
        inventory.add(passport);
        inventory.add(ticket);
        System.out.println("\nTEST 2: " + inventory.describe());

        // Test 3: Check existing item
        System.out.println("\nTEST 3: " + inventory.has("passport"));

        // Test 4: Remove item
        Item removed = inventory.remove("PASSPORT");
        System.out.println("\nTEST 4: " + removed.getName());

        // Test 5: Check after removal
        System.out.println("\nTEST 5: " + inventory.has("passport"));

        // Test 6: Remove nonexistent item
        System.out.println("\nTEST 6: " + inventory.remove("Laptop"));

        // Test 7: Reject null item
        try {
            inventory.add(null);
            System.out.println("\nTEST 7: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("\nTEST 7: PASSED");
        }
    }
}
