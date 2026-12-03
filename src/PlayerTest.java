
public class PlayerTest {

    public static void main(String[] args) {

        Location airport = new Location("Airport", "Starting location");
        Location station = new Location("Station", "Train station");

        Player player = new Player(airport);

        // TEST 1: Initial location
        System.out.println("TEST 1: " +
                player.getLocation().getName());

        // TEST 2: Initial money
        System.out.println("TEST 2: " + player.getMoney());

        // TEST 3: Initial energy
        System.out.println("TEST 3: " + player.getEnergy());

        // TEST 4: Change location
        player.setLocation(station);
        System.out.println("TEST 4: " +
                player.getLocation().getName());

        // TEST 5: Spend money successfully
        System.out.println("TEST 5: " + player.spend(30));
        System.out.println("Remaining money: " + player.getMoney());

        // TEST 6: Insufficient money
        System.out.println("TEST 6: " + player.spend(200));

        // TEST 7: Negative spending
        System.out.println("TEST 7: " + player.spend(-20));

        // TEST 8: Reduce energy
        player.changeEnergy(-40);
        System.out.println("TEST 8: " + player.getEnergy());

        // TEST 9: Energy cannot exceed 100
        player.changeEnergy(200);
        System.out.println("TEST 9: " + player.getEnergy());

        // TEST 10: Energy cannot go below zero
        player.changeEnergy(-200);
        System.out.println("TEST 10: " + player.getEnergy());

        // TEST 11: Inventory exists
        System.out.println("TEST 11: " +
                (player.getInventory() != null));

        // TEST 12: Null location
        try {
            player.setLocation(null);
            System.out.println("TEST 12: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 12: PASSED");
        }

        // TEST 13: Null starting location
        try {
            Player invalidPlayer = new Player(null);
            System.out.println("TEST 13: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("TEST 13: PASSED");
        }
    }
}
