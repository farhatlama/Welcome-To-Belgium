
public class HelperTest {
    public static void main(String[] args) {

        Location location = new Location("Night Shop", "A small shop.");
        Player player = new Player(location);

        Helper student = new Helper(
                "Student",
                "A friendly student who studies in Brussels."
        );

        // TEST 1: First interaction
        System.out.println("TEST 1: First interaction");
        System.out.println(student.interact(player));

        // TEST 2: Check Coffee received
        System.out.println("\nTEST 2: Coffee received");
        System.out.println(player.getInventory().has("Coffee"));

        // TEST 3: Second interaction
        System.out.println("\nTEST 3: Second interaction");
        System.out.println(student.interact(player));

        // TEST 4: Check only one Coffee
        System.out.println("\nTEST 4: Inventory after second interaction");
        System.out.println(player.getInventory().describe());

        // TEST 5: Use Coffee
        Consumable coffee = new Consumable(
                "Coffee",
                "Restores energy.",
                15
        );

        player.getInventory().add(coffee);
        player.changeEnergy(-30);

        System.out.println("\nTEST 5: Energy before Coffee");
        System.out.println(player.getEnergy());

        coffee.use(player);

        System.out.println("\nTEST 6: Energy after Coffee");
        System.out.println(player.getEnergy());

        System.out.println("\nTEST 7: Coffee removed after use");
        System.out.println(player.getInventory().has("Coffee"));
    }
}
