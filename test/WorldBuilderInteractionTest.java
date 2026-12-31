
/**
 * Checks interactions with the locations and people created by the world builder.
 */
public class WorldBuilderInteractionTest {

    /** Creates a runner for this test class. */
    public WorldBuilderInteractionTest() {
    }

    /**
     * Runs the checks described by this test class.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {

        WorldBuilder world = new WorldBuilder();

        // Create player at Arrivals Hall
        Player player = new Player(world.getStartLocation());

        // Give player starting items
        world.giveStartingItems(player);

        System.out.println("Before interaction:");
        System.out.println(player.getInventory().describe());

        // Test 1: Baggage Clerk
        System.out.println("\n--- Test 1: Baggage Clerk ---");

        Location baggageDesk = world.getBaggageDesk();
        Person baggageClerk = baggageDesk.getPeople().get(0);

        System.out.println(((Official) baggageClerk).interact(player));

        System.out.println("Has Passport: "
                + player.getInventory().has("Passport"));

        System.out.println("Has Suitcase: "
                + player.getInventory().has("Suitcase"));

        // Test 2: Airport Ticket Machine
        System.out.println("\n--- Test 2: Airport Ticket Machine ---");

        Location airportPlatform = world.getAirportPlatform();
        Person ticketMachine = airportPlatform.getPeople().get(0);

        System.out.println("Money before purchase: EUR " + player.getMoney());
        System.out.println(ticketMachine.interact(player));
        System.out.println("Money after purchase: EUR " + player.getMoney());

        System.out.println("Has Train Ticket: "
                + player.getInventory().has("Train Ticket"));

        // Test 3: International Officer
        System.out.println("\n--- Test 3: International Officer ---");

        Location campus = world.getCampus();
        Person internationalOfficer = campus.getPeople().get(0);

        System.out.println(internationalOfficer.interact(player));

        System.out.println("Has Acceptance Letter: "
                + player.getInventory().has("Acceptance Letter"));

        System.out.println("Has Attestation: "
                + player.getInventory().has("Attestation"));

        // Test 4: Banker
        System.out.println("\n--- Test 4: Banker ---");

        Location bank = world.getBank();
        Person banker = bank.getPeople().get(0);

        System.out.println("Money before interaction: EUR " + player.getMoney());
        System.out.println(banker.interact(player));

        System.out.println("Has Attestation: "
                + player.getInventory().has("Attestation"));

        System.out.println("Has Bank Card: "
                + player.getInventory().has("Bank Card"));

        // Test 5: Landlady
        System.out.println("\n--- Test 5: Landlady ---");

        Location studentFlat = world.getStudentFlat();
        Person landlady = studentFlat.getPeople().get(0);

        System.out.println(landlady.interact(player));

        System.out.println("Has Bank Card: "
                + player.getInventory().has("Bank Card"));

        System.out.println("Has Rental Contract: "
                + player.getInventory().has("Rental Contract"));

        // Test 6: Commune Clerk
        System.out.println("\n--- Test 6: Commune Clerk ---");

        Location communeOffice = world.getCommuneOffice();
        Person communeClerk = communeOffice.getPeople().get(0);

        System.out.println(communeClerk.interact(player));

        System.out.println("Has Rental Contract: "
                + player.getInventory().has("Rental Contract"));

        System.out.println("Has Residence Card: "
                + player.getInventory().has("Residence Card"));

        // Test 7: Metro Ticket Machine
        System.out.println("\n--- Test 7: Metro Ticket Machine ---");

        Location metroStation = world.getMetroStation();
        Person metroMachine = metroStation.getPeople().get(0);

        System.out.println("Money before purchase: EUR " + player.getMoney());
        System.out.println(metroMachine.interact(player));
        System.out.println("Money after purchase: EUR " + player.getMoney());

        System.out.println("Has MOBIB: "
                + player.getInventory().has("MOBIB"));

        // Test 8: Shop Owner
        System.out.println("\n--- Test 8: Shop Owner ---");

        Location nightShop = world.getNightShop();
        Person shopOwner = nightShop.getPeople().get(0);

        System.out.println("Money before purchase: EUR " + player.getMoney());
        System.out.println(shopOwner.interact(player));
        System.out.println("Money after purchase: EUR " + player.getMoney());

        System.out.println("Has Waffle: "
                + player.getInventory().has("Waffle"));

        // Test 9: Student Helper
        System.out.println("\n--- Test 9: Student Helper ---");

        Person student = nightShop.getPeople().get(1);

        System.out.println(student.interact(player));

        System.out.println("\nAfter interaction:");
        System.out.println(player.getInventory().describe());

        System.out.println("\nTalking to Student again:");
        System.out.println(student.interact(player));

        System.out.println("Has Coffee: "
                + player.getInventory().has("Coffee"));

        // Test 10: Kevin the Scammer
        System.out.println("\n--- Test 10: Kevin the Scammer ---");

        Location central = world.getBrusselsCentral();
        Person kevin = central.getPeople().get(0);

        System.out.println("Money before talking: EUR " + player.getMoney());

        System.out.println("\nFirst interaction:");
        System.out.println(kevin.interact(player));
        System.out.println("Money after first interaction: EUR " + player.getMoney());

        System.out.println("\nSecond interaction:");
        System.out.println(kevin.interact(player));
        System.out.println("Money after second interaction: EUR " + player.getMoney());

        System.out.println("\nThird interaction:");
        System.out.println(kevin.interact(player));
        System.out.println("Money after third interaction: EUR " + player.getMoney());

        // Test 11: Coffee
        System.out.println("\n--- Test 11: Coffee ---");

        Player coffeePlayer = new Player(world.getStartLocation());

        coffeePlayer.changeEnergy(-30);

        System.out.println("Energy before Coffee: "
                + coffeePlayer.getEnergy());

        Consumable coffee = new Consumable(
                "Coffee",
                "A coffee that restores 15 energy.",
                15
        );

        coffeePlayer.getInventory().add(coffee);

        System.out.println("\nUsing Coffee:");
        coffee.use(coffeePlayer);

        System.out.println("Energy after Coffee: "
                + coffeePlayer.getEnergy());

        System.out.println("Has Coffee: "
                + coffeePlayer.getInventory().has("Coffee"));

        // Test 12: Waffle
        System.out.println("\n--- Test 12: Waffle ---");

        Player wafflePlayer = new Player(world.getStartLocation());

        wafflePlayer.changeEnergy(-40);

        System.out.println("Energy before Waffle: "
                + wafflePlayer.getEnergy());

        Consumable waffle = new Consumable(
                "Waffle",
                "A waffle that restores 20 energy.",
                20
        );

        wafflePlayer.getInventory().add(waffle);

        System.out.println("\nUsing Waffle:");
        waffle.use(wafflePlayer);

        System.out.println("Energy after Waffle: "
                + wafflePlayer.getEnergy());

        System.out.println("Has Waffle: "
                + wafflePlayer.getInventory().has("Waffle"));

        // Test 13: Exit Requirements
        System.out.println("\n--- Test 13: Exit Requirements ---");

        WorldBuilder testWorld = new WorldBuilder();
        Player exitTestPlayer = new Player(testWorld.getStartLocation());

        // Test Suitcase requirement
        Exit suitcaseExit = testWorld.getStartLocation().getExit(Direction.SOUTH);

        System.out.println("\n1. Arrivals Hall south exit:");
        System.out.println("Without Suitcase: "
                + suitcaseExit.canPass(exitTestPlayer));

        exitTestPlayer.getInventory().add(
                new Document("Suitcase", "A travel suitcase.")
        );

        System.out.println("With Suitcase: "
                + suitcaseExit.canPass(exitTestPlayer));

        // Test Train Ticket requirement
        Exit trainExit = testWorld.getAirportPlatform().getExit(Direction.SOUTH);

        System.out.println("\n2. Airport Platform south exit:");
        System.out.println("Without Train Ticket: "
                + trainExit.canPass(exitTestPlayer));

        exitTestPlayer.getInventory().add(
                new Pass("Train Ticket", "A train ticket.", "Brussels Central")
        );

        System.out.println("With Train Ticket: "
                + trainExit.canPass(exitTestPlayer));

        // Test MOBIB requirement
        Exit metroExit = testWorld.getMetroStation().getExit(Direction.EAST);

        System.out.println("\n3. Metro Station east exit:");
        System.out.println("Without MOBIB: "
                + metroExit.canPass(exitTestPlayer));

        exitTestPlayer.getInventory().add(
                new Pass("MOBIB", "A public transport pass.", "Metro")
        );

        System.out.println("With MOBIB: "
                + metroExit.canPass(exitTestPlayer));

        // Test Residence Card requirement
        Exit lectureExit = testWorld.getCampus().getExit(Direction.EAST);

        System.out.println("\n4. Campus east exit:");
        System.out.println("Without Residence Card: "
                + lectureExit.canPass(exitTestPlayer));

        exitTestPlayer.getInventory().add(
                new Document("Residence Card", "A residence card.")
        );

        System.out.println("With Residence Card: "
                + lectureExit.canPass(exitTestPlayer));

        System.out.println("\nAll interaction tests completed!");
    }
}
