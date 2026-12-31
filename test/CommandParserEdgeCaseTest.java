
/**
 * Exercises command parsing for case, whitespace, targets, and invalid input.
 */
public class CommandParserEdgeCaseTest {

    /** Creates a runner for this test class. */
    public CommandParserEdgeCaseTest() {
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

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" COMMAND PARSER EDGE CASE TEST");
        System.out.println("==================================");

        CommandParser parser = new CommandParser();

        // 1. Basic commands
        System.out.println("\n--- 1. BASIC COMMANDS ---");

        check("GO recognised",
                parser.parse("go north").getWord() == CommandWord.GO);

        check("LOOK recognised",
                parser.parse("look").getWord() == CommandWord.LOOK);

        check("TAKE recognised",
                parser.parse("take passport").getWord() == CommandWord.TAKE);

        check("DROP recognised",
                parser.parse("drop passport").getWord() == CommandWord.DROP);

        check("INVENTORY recognised",
                parser.parse("inventory").getWord() == CommandWord.INVENTORY);

        check("TALK recognised",
                parser.parse("talk Kevin").getWord() == CommandWord.TALK);

        check("BUY recognised",
                parser.parse("buy waffle").getWord() == CommandWord.BUY);

        check("USE recognised",
                parser.parse("use coffee").getWord() == CommandWord.USE);

        check("HELP recognised",
                parser.parse("help").getWord() == CommandWord.HELP);

        check("QUIT recognised",
                parser.parse("quit").getWord() == CommandWord.QUIT);

        // 2. Case sensitivity
        System.out.println("\n--- 2. CASE HANDLING ---");

        check("Uppercase command recognised",
                parser.parse("GO NORTH").getWord() == CommandWord.GO);

        check("Mixed-case command recognised",
                parser.parse("TaKe Passport").getWord() == CommandWord.TAKE);

        check("Lowercase command recognised",
                parser.parse("talk Kevin").getWord() == CommandWord.TALK);

        // 3. Whitespace
        System.out.println("\n--- 3. WHITESPACE ---");

        check("Leading spaces ignored",
                parser.parse("   go north").getWord() == CommandWord.GO);

        check("Trailing spaces ignored in target",
                "north".equals(parser.parse("go north   ").getTarget()));

        check("Multiple spaces between words handled",
                "north".equals(parser.parse("go     north").getTarget()));

        check("Multiple spaces inside target normalised",
                "Brussels Central".equals(
                        parser.parse("go Brussels     Central").getTarget()));

        check("Tabs between words handled",
                "north".equals(parser.parse("go\t\tnorth").getTarget()));

        // 4. Targets
        System.out.println("\n--- 4. TARGET HANDLING ---");

        check("GO target extracted",
                "north".equals(parser.parse("go north").getTarget()));

        check("Multi-word target extracted",
                "Brussels Central".equals(
                        parser.parse("go Brussels Central").getTarget()));

        check("TAKE target extracted",
                "Train Ticket".equals(
                        parser.parse("take Train Ticket").getTarget()));

        check("Command without target has null target",
                parser.parse("help").getTarget() == null);

        check("Command without target reports no target",
                !parser.parse("help").hasTarget());

        check("Command with target reports target",
                parser.parse("go north").hasTarget());

        // 5. Empty and invalid inputs
        System.out.println("\n--- 5. EMPTY AND INVALID INPUTS ---");

        check("Empty input becomes UNKNOWN",
                parser.parse("").getWord() == CommandWord.UNKNOWN);

        check("Spaces-only input becomes UNKNOWN",
                parser.parse("     ").getWord() == CommandWord.UNKNOWN);

        check("Unknown command becomes UNKNOWN",
                parser.parse("dance").getWord() == CommandWord.UNKNOWN);

        check("Unknown command preserves target",
                "around".equals(parser.parse("dance around").getTarget()));

        check("Unknown command has no target when absent",
                parser.parse("dance").getTarget() == null);

        // 6. CommandWord.fromString
        System.out.println("\n--- 6. COMMAND WORD CONVERSION ---");

        check("fromString recognises GO",
                CommandWord.fromString("GO") == CommandWord.GO);

        check("fromString ignores case",
                CommandWord.fromString("qUiT") == CommandWord.QUIT);

        check("fromString handles unknown word",
                CommandWord.fromString("FLY") == CommandWord.UNKNOWN);

        check("fromString handles null",
                CommandWord.fromString(null) == CommandWord.UNKNOWN);

        // 7. Missing assignment commands
        System.out.println("\n--- 7. WAIT AND THINK ---");

        check("WAIT is recognised",
                parser.parse("wait").getWord() == CommandWord.WAIT);

        check("THINK is recognised",
                parser.parse("think").getWord() == CommandWord.THINK);

        // 8. Command class
        System.out.println("\n--- 8. COMMAND CLASS ---");

        Command command = new Command(
                CommandWord.GO, "north");

        check("Command stores its word",
                command.getWord() == CommandWord.GO);

        check("Command stores its target",
                "north".equals(command.getTarget()));

        check("Command with target returns true",
                command.hasTarget());

        Command noTarget = new Command(
                CommandWord.HELP, null);

        check("Command without target returns false",
                !noTarget.hasTarget());

        check("Command without target returns null",
                noTarget.getTarget() == null);

        // Final results
        System.out.println("\n==================================");
        System.out.println(" FINAL TEST RESULTS");
        System.out.println("==================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL COMMAND PARSER TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS NEED ATTENTION.");
        }
    }
}
