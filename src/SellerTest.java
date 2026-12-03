
public class SellerTest {
    public static void main(String[] args) {

        Location location = new Location("Night Shop", "A small shop.");
        Player player = new Player(location);

        // TEST 1: Seller without selling functionality
        Seller shopOwner = new Seller(
                "Shop Owner",
                "I sell food and drinks.",
                "Brussels Night Shop"
        );

        System.out.println("TEST 1: Basic seller");
        System.out.println("Name: " + shopOwner.getName());
        System.out.println("Shop: " + shopOwner.getShopName());
        System.out.println("Interaction: " + shopOwner.interact());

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

        // TEST 3: Successful purchase
        System.out.println("\nTEST 3: Successful purchase");
        System.out.println(seller.interact(player));

        System.out.println("Remaining money: " + player.getMoney());
        System.out.println("Has Waffle: "
                + player.getInventory().has("Waffle"));

        // TEST 4: Insufficient money
        player.spend(96);

        System.out.println("\nTEST 4: Insufficient money");
        System.out.println("Money before: " + player.getMoney());
        System.out.println(seller.interact(player));
        System.out.println("Money after: " + player.getMoney());

        // TEST 5: Invalid seller interaction
        System.out.println("\nTEST 5: Null player");

        try {
            seller.interact(null);
            System.out.println("FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("PASSED");
        }
    }
}
