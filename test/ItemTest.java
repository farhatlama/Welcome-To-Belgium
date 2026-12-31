
/**
 * Exercises item behavior and shared item properties.
 */
public class ItemTest {

    /** Creates a runner for this test class. */
    public ItemTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        // TEST 1: Create an item
        Item passport = new Document(
                "Passport",
                "Your passport."
        );

        System.out.println("TEST 1: " + passport.getName());

        // TEST 2: Get description
        System.out.println("TEST 2: " + passport.getDescription());

        // TEST 3: Check another item
        Item ticket = new Pass(
                "Ticket",
                "A train ticket.",
                "Brussels Central"
        );

        System.out.println("TEST 3: " + ticket.getName());

        // TEST 4: Check null name
        try {
            new Document(null, "Travel document");
            System.out.println("TEST 4: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 4: PASSED");
        }

        // TEST 5: Check empty name
        try {
            new Document("", "Travel document");
            System.out.println("TEST 5: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 5: PASSED");
        }

        // TEST 6: Check null description
        try {
            new Document("Passport", null);
            System.out.println("TEST 6: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 6: PASSED");
        }
    }
}
