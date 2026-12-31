
/**
 * Checks that required documents cannot be dropped.
 */
public class DocumentProtectionTest {

    /** Creates a runner for this test class. */
    public DocumentProtectionTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("=== DOCUMENT PROTECTION TEST ===");

        Item normalItem = new Consumable("Map", "A city map.", 1);

        Document passport = new Document(
                "Passport", "Official identification.");

        Document acceptanceLetter = new Document(
                "Acceptance Letter", "University admission.");

        check("Normal item can be dropped",
                normalItem.canDrop());

        check("Passport cannot be dropped",
                !passport.canDrop());

        check("Acceptance Letter cannot be dropped",
                !acceptanceLetter.canDrop());

        check("Copied document cannot be dropped",
                !passport.copy().canDrop());

        System.out.println("\nAll document protection tests completed.");
    }

    private static void check(String description, boolean condition) {
        System.out.println(
                (condition ? "PASSED: " : "FAILED: ") + description);
    }
}
