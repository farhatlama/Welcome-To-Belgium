
public class OfficialTest {
    public static void main(String[] args) {

        Location location = new Location("Bank", "A bank.");
        Player player = new Player(location);

        Item attestation = new Document(
                "Attestation",
                "Proof of financial means."
        );

        Item bankCard = new Document(
                "Bank Card",
                "A Belgian bank card."
        );

        Official banker = new Official(
                "Bank Employee",
                "Please provide your financial documents.",
                "Attestation",
                bankCard
        );

        System.out.println("TEST 1: Official details");
        System.out.println("Name: " + banker.getName());
        System.out.println("Description: " + banker.getDescription());

        System.out.println("\nTEST 2: Without required document");
        System.out.println(banker.interact(player));

        System.out.println("\nTEST 3: Give required document");
        player.getInventory().add(attestation);

        System.out.println(banker.interact(player));

        System.out.println("\nTEST 4: Check inventory");
        System.out.println(player.getInventory().describe());

        System.out.println("\nTEST 5: Check required document removed");
        System.out.println(player.getInventory().has("Attestation"));

        System.out.println("\nTEST 6: Check reward received");
        System.out.println(player.getInventory().has("Bank Card"));
    }
}
