
/**
 * Checks scammer interactions and reserve-related messages.
 */
public class ScammerTest {

    /** Creates a runner for this test class. */
    public ScammerTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        Location location = new Location(
                "Brussels Central",
                "The city centre."
        );

        Player player = new Player(location);

        Scammer kevin = new Scammer(
                "Kevin",
                "A suspicious man offering a cheap studio."
        );

        System.out.println("Starting money: EUR" + player.getMoney());

        // TEST 1: First interaction - Kevin makes an offer
        System.out.println("\nTEST 1: First interaction");
        System.out.println(kevin.interact(player));
        System.out.println("Money: EUR " + player.getMoney());

        // TEST 2: Second interaction - Kevin takes EUR 50
        System.out.println("\nTEST 2: Second interaction");
        System.out.println(kevin.interact(player));
        System.out.println("Money: EUR " + player.getMoney());

        // TEST 3: Third interaction - Kevin cannot scam again
        System.out.println("\nTEST 3: Third interaction");
        System.out.println(kevin.interact(player));
        System.out.println("Money: EUR " + player.getMoney());

        // TEST 4: Verify final money
        System.out.println("\nTEST 4: Final money check");
        System.out.println(player.getMoney() == 50 ? "PASSED" : "FAILED");

        WorldBuilder world = new WorldBuilder();
        Player protectedPlayer = new Player(world.getStartLocation());
        world.giveStartingItems(protectedPlayer);
        protectedPlayer.spend(40);
        Scammer protectedKevin = new Scammer(
                "Kevin", "A suspicious man offering a cheap studio.");
        protectedKevin.interact(protectedPlayer);
        String protectedMessage = protectedKevin.interact(protectedPlayer);

        System.out.println("\nTEST 5: Reserve message with more than EUR 50");
        System.out.println(protectedMessage.contains(
                "keep money for your MOBIB")
                && protectedPlayer.getMoney() == 60 ? "PASSED" : "FAILED");
    }
}
