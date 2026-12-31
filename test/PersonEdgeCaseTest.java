
/**
 * Checks official, helper, and scammer interactions and edge cases.
 */
public class PersonEdgeCaseTest {

    /** Creates a runner for this test class. */
    public PersonEdgeCaseTest() {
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

    private static long countItem(Player player, String itemName) {
        return player.getInventory().getItems().stream()
                .filter(item ->
                        item.getName().equalsIgnoreCase(itemName))
                .count();
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" PERSON EDGE CASE TEST");
        System.out.println("==================================");

        Location location = new Location("Brussels", "City centre.");

        // ==========================================
        // 1. OFFICIAL
        // ==========================================

        System.out.println("\n--- 1. OFFICIAL ---");

        Player player = new Player(location);

        Document reward = new Document(
                "Suitcase", "A suitcase for your belongings.");

        Official official = new Official(
                "Baggage Clerk",
                "Please show your passport.",
                "Passport",
                reward
        );

        String missingMessage = official.interact(player);

        check("Official refuses without required item",
                missingMessage.contains("You need Passport"));

        check("No reward given when requirement is missing",
                !player.getInventory().has("Suitcase"));

        // Give the required item.
        player.getInventory().add(
                new Document("Passport", "Your passport.")
        );

        String successMessage = official.interact(player);

        check("Official accepts required item",
                successMessage.contains("Thank you"));

        check("Required item is removed",
                !player.getInventory().has("Passport"));

        check("Reward is added",
                player.getInventory().has("Suitcase"));

        check("Reward is given only once",
                countItem(player, "Suitcase") == 1);

        // Try interacting again.
        String repeatMessage = official.interact(player);

        check("Repeated exchange is rejected",
                repeatMessage.contains("You need Passport"));

        check("Repeated interaction gives no duplicate reward",
                countItem(player, "Suitcase") == 1);

        // Official without an exchange.
        Official normalOfficial = new Official(
                "Receptionist",
                "Welcome to the university."
        );

        String normalMessage = normalOfficial.interact(player);

        check("Official without exchange gives description",
                normalMessage.contains("Welcome to the university"));

        checkThrows("Official rejects null player",
                () -> official.interact(null));

        checkThrows("Official without exchange rejects null player",
                () -> normalOfficial.interact(null));

        checkThrows("Official rejects blank required item",
                () -> new Official(
                        "Official", "Description", " ", reward));

        checkThrows("Official rejects null required item",
                () -> new Official(
                        "Official", "Description", null, reward));

        checkThrows("Official rejects null reward",
                () -> new Official(
                        "Official", "Description", "Passport", null));

        // ==========================================
        // 2. HELPER
        // ==========================================

        System.out.println("\n--- 2. HELPER ---");

        Player helperPlayer = new Player(location);

        Helper helper = new Helper(
                "Student",
                "A friendly university student."
        );

        String firstHelp = helper.interact(helperPlayer);

        check("First interaction gives advice",
                firstHelp.contains("international office"));

        check("First interaction offers free coffee",
                firstHelp.contains("free coffee"));

        check("First interaction gives one coffee",
                countItem(helperPlayer, "Coffee") == 1);

        String secondHelp = helper.interact(helperPlayer);

        check("Second interaction still gives advice",
                secondHelp.contains("international office"));

        check("Second interaction does not offer another free coffee",
                !secondHelp.contains("free coffee"));

        check("Second interaction gives no duplicate coffee",
                countItem(helperPlayer, "Coffee") == 1);

        helper.interact(helperPlayer);
        helper.interact(helperPlayer);

        check("Repeated interactions never duplicate coffee",
                countItem(helperPlayer, "Coffee") == 1);

        checkThrows("Helper rejects null player",
                () -> helper.interact(null));

        // ==========================================
        // 3. SCAMMER - NORMAL CASE
        // ==========================================

        System.out.println("\n--- 3. SCAMMER NORMAL CASE ---");

        Player scamPlayer = new Player(location);

        Scammer scammer = new Scammer(
                "Kevin",
                "A suspicious person."
        );

        int startingMoney = scamPlayer.getMoney();

        String firstOffer = scammer.interact(scamPlayer);

        check("First interaction makes an offer",
                firstOffer.contains("cheap studio"));

        check("First offer asks for 50 euros",
                firstOffer.contains("50 euros"));

        check("First offer does not take money",
                scamPlayer.getMoney() == startingMoney);

        String scamMessage = scammer.interact(scamPlayer);

        check("Second interaction scams the player",
                scamMessage.contains("You have been scammed"));

        check("Scammer deducts exactly 50 euros",
                scamPlayer.getMoney() == startingMoney - 50);

        int moneyAfterScam = scamPlayer.getMoney();

        String thirdMessage = scammer.interact(scamPlayer);

        check("Third interaction says money was already taken",
                thirdMessage.contains("already got your money"));

        check("Scammer does not take money twice",
                scamPlayer.getMoney() == moneyAfterScam);

        // ==========================================
        // 4. SCAMMER - INSUFFICIENT MONEY
        // ==========================================

        System.out.println("\n--- 4. SCAMMER INSUFFICIENT MONEY ---");

        Player poorPlayer = new Player(location);

        // Spend all starting money.
        boolean spentAll = poorPlayer.spend(poorPlayer.getMoney());

        check("Player can spend all starting money",
                spentAll);

        int moneyBeforeScam = poorPlayer.getMoney();

        Scammer secondScammer = new Scammer(
                "Fake Agent",
                "Offers a cheap apartment."
        );

        secondScammer.interact(poorPlayer);

        String failedScam = secondScammer.interact(poorPlayer);

        check("Scammer reports insufficient money",
                failedScam.contains("don't even have"));

        check("Insufficient money does not create negative balance",
                poorPlayer.getMoney() == moneyBeforeScam);

        // ==========================================
        // 5. SCAMMER NULL PLAYER
        // ==========================================

        System.out.println("\n--- 5. NULL PLAYER ---");

        checkThrows("Scammer rejects null player",
                () -> scammer.interact(null));

        checkThrows("New scammer rejects null player",
                () -> new Scammer("Kevin", "A scammer.")
                        .interact(null));

        // ==========================================
        // FINAL RESULTS
        // ==========================================

        System.out.println("\n==================================");
        System.out.println(" FINAL TEST RESULTS");
        System.out.println("==================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL PERSON EDGE CASE TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS NEED ATTENTION.");
        }
    }
}
