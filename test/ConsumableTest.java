
public class ConsumableTest {

    public static void main(String[] args) {

        Location location = new Location("Night Shop", "A small shop.");
        Player player = new Player(location);

        Consumable coffee = new Consumable(
                "Coffee",
                "A hot coffee.",
                15
        );

        // Reduce energy to 70 for testing
        player.changeEnergy(-30);

        // Add coffee to inventory
        player.getInventory().add(coffee);

        System.out.println("Energy before: " + player.getEnergy());
        System.out.println("Inventory before:");
        System.out.println(player.getInventory().describe());

        // Use coffee
        coffee.use(player);

        System.out.println("\nEnergy after: " + player.getEnergy());
        System.out.println("Inventory after:");
        System.out.println(player.getInventory().describe());
    }
}
