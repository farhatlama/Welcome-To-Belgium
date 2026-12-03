
public class CompleteGameplayTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String message) {
        if (condition) {
            System.out.println("PASSED: " + message);
            passed++;
        } else {
            System.out.println("FAILED: " + message);
            failed++;
        }
    }

    private static Person findPerson(Location location, String name) {
        for (Person person : location.getPeople()) {
            if (person.getName().equalsIgnoreCase(name)) {
                return person;
            }
        }
        return null;
    }

    private static boolean move(Player player, String direction) {
        Exit exit = player.getLocation().getExit(direction);

        if (exit == null) {
            System.out.println("FAILED: No exit in direction " + direction);
            failed++;
            return false;
        }

        if (!exit.canPass(player)) {
            System.out.println("FAILED: Cannot pass " + direction
                    + ". Required item: " + exit.getRequiredItem());
            failed++;
            return false;
        }

        player.setLocation(exit.getDestination());
        player.changeEnergy(-5);

        System.out.println("Moved " + direction + " to "
                + player.getLocation().getName());

        passed++;
        return true;
    }

    private static boolean hasItem(Player player, String name) {
        return player.getInventory().has(name);
    }

    private static void finish() {
        System.out.println("\n========== FINAL RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("COMPLETE GAMEPLAY TEST PASSED!");
        } else {
            System.out.println("GAMEPLAY TEST FAILED.");
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     COMPLETE GAMEPLAY TEST");
        System.out.println("==================================");

        WorldBuilder world = new WorldBuilder();
        Player player = new Player(world.getStartLocation());

        world.giveStartingItems(player);

        System.out.println("\nSTARTING GAME");
        System.out.println("Location: " + player.getLocation().getName());
        System.out.println("Money: " + player.getMoney());
        System.out.println("Energy: " + player.getEnergy());

        check(hasItem(player, "Passport"), "Passport available");
        check(hasItem(player, "Acceptance Letter"),
                "Acceptance Letter available");

        // 1. Arrivals Hall -> Baggage Desk
        System.out.println("\n--- 1. COLLECT SUITCASE ---");

        if (!move(player, "east")) {
            finish();
            return;
        }

        Person baggageClerk =
                findPerson(world.getBaggageDesk(), "Baggage Clerk");

        check(baggageClerk instanceof Official,
                "Baggage Clerk found");

        if (!(baggageClerk instanceof Official)) {
            finish();
            return;
        }

        System.out.println(baggageClerk.interact(player));

        check(hasItem(player, "Suitcase"),
                "Suitcase received");

        // 2. Airport Platform and Train Ticket
        System.out.println("\n--- 2. BUY TRAIN TICKET ---");

        if (!move(player, "west")
                || !move(player, "south")) {
            finish();
            return;
        }

        Person airportSeller =
                findPerson(world.getAirportPlatform(),
                        "Airport Ticket Machine");

        check(airportSeller instanceof Seller,
                "Airport Ticket Machine found");

        if (!(airportSeller instanceof Seller)) {
            finish();
            return;
        }

        System.out.println(airportSeller.interact(player));

        check(hasItem(player, "Train Ticket"),
                "Train Ticket purchased");

        check(player.getMoney() == 90,
                "Money is 90 euros after ticket purchase");

        // 3. Travel to Brussels Central and Metro Station
        System.out.println("\n--- 3. BUY MOBIB ---");

        if (!move(player, "south")
                || !move(player, "south")) {
            finish();
            return;
        }

        Person metroSeller =
                findPerson(world.getMetroStation(),
                        "Metro Ticket Machine");

        check(metroSeller instanceof Seller,
                "Metro Ticket Machine found");

        if (!(metroSeller instanceof Seller)) {
            finish();
            return;
        }

        System.out.println(metroSeller.interact(player));

        check(hasItem(player, "MOBIB"),
                "MOBIB purchased");

        check(player.getMoney() == 75,
                "Money is 75 euros after MOBIB purchase");

        // 4. Campus and International Officer
        System.out.println("\n--- 4. GET ATTESTATION ---");

        if (!move(player, "south")) {
            finish();
            return;
        }

        Person internationalOfficer =
                findPerson(world.getCampus(), "International Officer");

        check(internationalOfficer instanceof Official,
                "International Officer found");

        if (!(internationalOfficer instanceof Official)) {
            finish();
            return;
        }

        System.out.println(internationalOfficer.interact(player));

        check(hasItem(player, "Attestation"),
                "Attestation received");

        check(!hasItem(player, "Acceptance Letter"),
                "Acceptance Letter exchanged");

        // 5. Bank and Bank Card
        System.out.println("\n--- 5. GET BANK CARD ---");

        if (!move(player, "north")
                || !move(player, "north")
                || !move(player, "east")) {
            finish();
            return;
        }

        Person banker =
                findPerson(world.getBank(), "Banker");

        check(banker instanceof Official, "Banker found");

        if (!(banker instanceof Official)) {
            finish();
            return;
        }

        System.out.println(banker.interact(player));

        check(hasItem(player, "Bank Card"),
                "Bank Card received");

        check(!hasItem(player, "Attestation"),
                "Attestation exchanged");

        // 6. Student Flat and Rental Contract
        System.out.println("\n--- 6. GET RENTAL CONTRACT ---");

        if (!move(player, "west")
                || !move(player, "south")
                || !move(player, "east")) {
            finish();
            return;
        }

        Person landlady =
                findPerson(world.getStudentFlat(), "Landlady");

        check(landlady instanceof Official, "Landlady found");

        if (!(landlady instanceof Official)) {
            finish();
            return;
        }

        System.out.println(landlady.interact(player));

        check(hasItem(player, "Rental Contract"),
                "Rental Contract received");

        check(!hasItem(player, "Bank Card"),
                "Bank Card exchanged");

        // 7. Commune Office and Residence Card
        System.out.println("\n--- 7. GET RESIDENCE CARD ---");

        if (!move(player, "west")
                || !move(player, "north")
                || !move(player, "north")) {
            finish();
            return;
        }

        Person communeClerk =
                findPerson(world.getCommuneOffice(), "Commune Clerk");

        check(communeClerk instanceof Official,
                "Commune Clerk found");

        if (!(communeClerk instanceof Official)) {
            finish();
            return;
        }

        System.out.println(communeClerk.interact(player));

        check(hasItem(player, "Residence Card"),
                "Residence Card received");

        check(!hasItem(player, "Rental Contract"),
                "Rental Contract exchanged");

        // 8. Reach Lecture Hall
        System.out.println("\n--- 8. REACH LECTURE HALL ---");

        if (!move(player, "south")
                || !move(player, "south")
                || !move(player, "south")
                || !move(player, "east")) {
            finish();
            return;
        }

        check(player.getLocation().equals(world.getGoalLocation()),
                "Player reached Lecture Hall");

        check(player.getEnergy() > 0,
                "Player still has energy");

        check(player.getMoney() > 0,
                "Player still has money");

        System.out.println("\nFINAL PLAYER STATUS");
        System.out.println("Location: " + player.getLocation().getName());
        System.out.println("Money: " + player.getMoney());
        System.out.println("Energy: " + player.getEnergy());
        System.out.println(player.getInventory().describe());

        finish();
    }
}
