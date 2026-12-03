
public class ItemTest {

    public static void main(String[] args) {

        // TEST 1: Create an item
        Item passport = new Item(
                "Passport",
                "Your passport."
        );

        System.out.println("TEST 1: " + passport.getName());

        // TEST 2: Get description
        System.out.println("TEST 2: " + passport.getDescription());

        // TEST 3: Check another item
        Item ticket = new Item(
                "Ticket",
                "A train ticket."
        );

        System.out.println("TEST 3: " + ticket.getName());

        // TEST 4: Check null name
        try {
            new Item(null, "Travel document");
            System.out.println("TEST 4: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 4: PASSED");
        }

        // TEST 5: Check empty name
        try {
            new Item("", "Travel document");
            System.out.println("TEST 5: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 5: PASSED");
        }

        // TEST 6: Check null description
        try {
            new Item("Passport", null);
            System.out.println("TEST 6: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 6: PASSED");
        }
    }
}
