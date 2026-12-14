
public class SellerTest {

    public static void main(String[] args) {

        Location location = new Location("Night Shop", "A small shop.");
        Player player = new Player(location);

        // TEST 1: Basic seller
        Seller shopOwner = new Seller(
                "Shop Owner",
                "I sell food and drinks.",
                "Brussels Night Shop"
        );

        System.out.println("TEST 1: Basic seller");
        System.out.println("Name: " + shopOwner.getName());
        System.out.println("Shop: " + shopOwner.getShopName());
        System.out.println("Interaction: " + shopOwner.interact(player));

        // TEST 2: Seller with selling functionality
        Item waffle = new Consumable(
                "Waffle",
                "A delicious Belgian waffle.",
                20
        );

        Seller seller = new Seller(
                "Waffle Seller",
                "Fresh Belgian waffles.",
                "Belgian Shop",
                waffle,
                4
        );

        System.out.println("\nTEST 2: Before purchase");
        System.out.println("Money: " + player.getMoney());
        System.out.println("Has Waffle: "
                + player.getInventory().has("Waffle"));

        // TEST 3: First purchase
        System.out.println("\nTEST 3: First purchase");
        System.out.println(seller.buy(player));

        // TEST 4: Second purchase
        System.out.println("\nTEST 4: Second purchase");
        System.out.println(seller.buy(player));

        System.out.println("Remaining money: " + player.getMoney());

        // TEST 5: Check that both purchases are separate objects
        Item firstWaffle = player.getInventory().getItems().get(0);
        Item secondWaffle = player.getInventory().getItems().get(1);

        System.out.println("\nTEST 5: Stock copy verification");
        System.out.println("Both items have the same name: "
                + firstWaffle.getName().equals(secondWaffle.getName()));

        System.out.println("Different objects: "
                + (firstWaffle != secondWaffle));

        System.out.println("Both are Consumable: "
                + (firstWaffle instanceof Consumable
                && secondWaffle instanceof Consumable));

        // TEST 6: Insufficient money
        player.spend(player.getMoney());

        System.out.println("\nTEST 6: Insufficient money");
        System.out.println("Money before: " + player.getMoney());
        System.out.println(seller.buy(player));
        System.out.println("Money after: " + player.getMoney());

        // TEST 7: Null player
        System.out.println("\nTEST 7: Null player");

        try {
            seller.buy(null);
            System.out.println("FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("PASSED");
        }
    }
}
