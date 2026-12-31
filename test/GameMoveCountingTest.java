
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Checks move counting for free, failed, and successful game commands.
 */
public class GameMoveCountingTest {

    /** Creates a runner for this test class. */
    public GameMoveCountingTest() {
    }

    private static int passed = 0;
    private static int failed = 0;

    private static String runGame(String command) throws Exception {
        // Save the original input and output streams
        java.io.InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            // Give the game one command followed by quit
            String input = command + "\nquit\n";

            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)));

            System.setOut(new PrintStream(output));

            Game game = new Game();
            game.play();

        } finally {
            // Restore the original streams
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        return output.toString();
    }

    private static int getMoveCount(String output) {
        Pattern pattern = Pattern.compile("Moves:\\s*(\\d+)/(\\d+)");
        Matcher matcher = pattern.matcher(output);

        int lastCount = 0;

        while (matcher.find()) {
            lastCount = Integer.parseInt(matcher.group(1));
        }

        return lastCount;
    }

    private static void test(String description, String command,
                             int expectedMoves) throws Exception {

        String output = runGame(command);
        int actualMoves = getMoveCount(output);

        if (actualMoves == expectedMoves) {
            System.out.println("PASSED: " + description);
            passed++;
        } else {
            System.out.println("FAILED: " + description
                    + " | Expected: " + expectedMoves
                    + " | Actual: " + actualMoves);
            failed++;
        }
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     * @throws Exception if a simulated game command cannot be executed
     */
    public static void main(String[] args) throws Exception {

        System.out.println("===== GAME MOVE COUNTING TESTS =====");

        // Free commands
        test("LOOK does not cost a move", "look", 0);
        test("INVENTORY does not cost a move", "inventory", 0);
        test("HELP does not cost a move", "help", 0);
        test("Unknown command does not cost a move", "something", 0);

        // Actions that should cost a move even when unsuccessful
        test("Blocked GO costs a move", "go south", 1);
        test("TAKE missing item costs a move", "take banana", 1);
        test("DROP missing item costs a move", "drop banana", 1);
        test("TALK to missing person costs a move", "talk nobody", 1);
        test("USE missing item costs a move", "use banana", 1);
        test("WAIT costs one move", "wait", 1);
        test("WAIT works with uppercase command", "WAIT", 1);
        test("WAIT works with extra spaces", "  wait  ", 1);

        // Document protection
        test("Trying to drop Passport costs a move", "drop passport", 1);

        // Successful movement
        test("Successful GO costs a move", "go east", 1);

        System.out.println("\n===== RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
