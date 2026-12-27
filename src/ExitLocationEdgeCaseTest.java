
public class ExitLocationEdgeCaseTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String description, boolean condition) {
        if (condition) {
            System.out.println("PASSED: " + description);
            passed++;
        } else {
            System.out.println("FAILED: " + description);
            failed++;
        }
    }

    private static void checkThrows(
            String description,
            Runnable action
    ) {
        try {
            action.run();
            check(description, false);
        } catch (IllegalArgumentException e) {
            check(description, true);
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" EXIT AND LOCATION EDGE CASE TEST");
        System.out.println("==================================");

        Location airport = new Location(
                "Airport", "Brussels Airport.");

        Location station = new Location(
                "Station", "Brussels Central Station.");

        Player player = new Player(airport);

        // ==========================================
        // 1. LOCATION CONSTRUCTOR
        // ==========================================

        System.out.println("\n--- 1. LOCATION CONSTRUCTOR ---");

        check("Location name is correct",
                airport.getName().equals("Airport"));

        checkThrows("Null location name rejected",
                () -> new Location(null, "Description"));

        checkThrows("Blank location name rejected",
                () -> new Location(" ", "Description"));

        checkThrows("Null location description rejected",
                () -> new Location("Test", null));

        checkThrows("Blank location description rejected",
                () -> new Location("Test", " "));

        // ==========================================
        // 2. EXIT CREATION
        // ==========================================

        System.out.println("\n--- 2. EXIT CREATION ---");

        Exit openExit = new Exit(station, null);

        check("Exit destination is correct",
                openExit.getDestination() == station);

        check("Open exit has no requirement",
                openExit.getRequiredItem() == null);

        check("Open exit allows player without items",
                openExit.canPass(player));

        check("Open exit rejects null player",
                !openExit.canPass(null));

        checkThrows("Exit rejects null destination",
                () -> new Exit(null, null));

        // ==========================================
        // 3. LOCKED EXIT
        // ==========================================

        System.out.println("\n--- 3. LOCKED EXIT ---");

        Exit lockedExit = new Exit(station, "Train Ticket");

        check("Locked exit stores requirement",
                lockedExit.getRequiredItem().equals("Train Ticket"));

        check("Player cannot pass without required item",
                !lockedExit.canPass(player));

        player.getInventory().add(
                new Document("Passport", "Identification.")
        );

        check("Wrong item does not unlock exit",
                !lockedExit.canPass(player));

        player.getInventory().add(
                new Pass("Train Ticket",
                        "Train ticket.",
                        "Brussels Central")
        );

        check("Correct item name unlocks exit",
                lockedExit.canPass(player));

        // ==========================================
        // 4. PASS ACCESS REQUIREMENT
        // ==========================================

        System.out.println("\n--- 4. PASS ACCESS ---");

        Location metro = new Location(
                "Metro Station", "Metro station.");

        Exit metroExit = new Exit(metro, "Metro");
        player.getInventory().add(
                new Pass("MOBIB", "Metro travel pass.", "Metro")
        );

        check("Pass access unlocks matching exit",
                metroExit.canPass(player));

        Exit wrongExit = new Exit(metro, "Antwerp");

        check("Pass cannot unlock unrelated destination",
                !wrongExit.canPass(player));

        // ==========================================
        // 5. ADDING AND GETTING EXITS
        // ==========================================

        System.out.println("\n--- 5. LOCATION EXITS ---");

        Location first = new Location("First", "First location.");
        Location second = new Location("Second", "Second location.");

        first.addExit("NORTH", second);

        check("Exit can be retrieved using lowercase",
                first.getExit("north") != null);

        check("Exit can be retrieved using uppercase",
                first.getExit("NORTH") != null);

        check("Exit destination is correct",
                first.getExit("north").getDestination() == second);

        first.addExit("south", second, "Passport");

        check("Exit with requirement is added",
                first.getExit("south") != null
                        && first.getExit("south")
                        .getRequiredItem().equals("Passport"));

        check("Missing exit returns null",
                first.getExit("east") == null);

        check("Null direction returns null",
                first.getExit(null) == null);

        check("Blank direction returns null",
                first.getExit(" ") == null);

        checkThrows("Null exit direction rejected",
                () -> first.addExit(null, second));

        checkThrows("Blank exit direction rejected",
                () -> first.addExit(" ", second));

        checkThrows("Null exit destination rejected",
                () -> first.addExit("west", null));

        // ==========================================
        // 6. ADDING AND REMOVING ITEMS
        // ==========================================

        System.out.println("\n--- 6. LOCATION ITEMS ---");

        Location shop = new Location("Shop", "A small shop.");

        Item waffle = new Consumable(
                "Waffle", "Belgian waffle.", 20);

        shop.addItem(waffle);

        check("Item added to location",
                shop.getItems().size() == 1);

        check("Added item has correct name",
                shop.getItems().get(0).getName().equals("Waffle"));

        Item removed = shop.removeItem("waffle");

        check("Item removed case-insensitively",
                removed != null
                        && removed.getName().equals("Waffle"));

        check("Location becomes empty after removal",
                shop.getItems().isEmpty());

        check("Removing missing item returns null",
                shop.removeItem("Coffee") == null);

        check("Removing null item name returns null",
                shop.removeItem(null) == null);

        check("Removing blank item name returns null",
                shop.removeItem(" ") == null);

        checkThrows("Location rejects null item",
                () -> shop.addItem(null));

        // ==========================================
        // 7. DUPLICATE ITEMS
        // ==========================================

        System.out.println("\n--- 7. DUPLICATE ITEMS ---");

        shop.addItem(new Consumable("Map", "First map.", 1));
        shop.addItem(new Consumable("Map", "Second map.", 1));

        check("Location accepts duplicate items",
                shop.getItems().size() == 2);

        Item firstMap = shop.removeItem("Map");

        check("Only first matching item is removed",
                firstMap != null
                        && shop.getItems().size() == 1);

        check("Second matching item remains",
                shop.getItems().get(0).getName().equals("Map"));

        // ==========================================
        // 8. DEFENSIVE LIST COPIES
        // ==========================================

        System.out.println("\n--- 8. DEFENSIVE LIST COPIES ---");

        shop.addPerson(new Helper(
                "Student", "A helpful student."));

        int originalItemCount = shop.getItems().size();
        int originalPeopleCount = shop.getPeople().size();

        shop.getItems().clear();
        shop.getPeople().clear();

        check("Changing returned item list does not affect location",
                shop.getItems().size() == originalItemCount);

        check("Changing returned people list does not affect location",
                shop.getPeople().size() == originalPeopleCount);

        // ==========================================
        // 9. ADDING PEOPLE
        // ==========================================

        System.out.println("\n--- 9. LOCATION PEOPLE ---");

        Location university = new Location(
                "University", "University campus.");

        Helper helper = new Helper(
                "Student", "A helpful student.");

        university.addPerson(helper);

        check("Person added successfully",
                university.getPeople().size() == 1);

        check("Correct person is stored",
                university.getPeople().get(0) == helper);

        checkThrows("Location rejects null person",
                () -> university.addPerson(null));

        // ==========================================
        // 10. LOCATION DESCRIPTION
        // ==========================================

        System.out.println("\n--- 10. LOCATION DESCRIPTION ---");

        Location described = new Location(
                "Library", "A quiet place to study.");

        described.addItem(
                new Document("Book", "A study book."));

        described.addPerson(
                new Helper("Student", "A helpful student."));

        described.addExit("north", station);

        String description = described.describe();

        check("Description contains location name",
                description.contains("Library"));

        check("Description contains location details",
                description.contains("A quiet place to study"));

        check("Description contains item name",
                description.contains("Book"));

        check("Description contains person name",
                description.contains("Student"));

        check("Description contains exit direction",
                description.contains("north"));

        check("Empty location reports no items",
                airport.describe().contains("No items here."));

        check("Empty location reports nobody",
                airport.describe().contains("Nobody here."));

        check("Empty location reports no exits",
                airport.describe().contains("No exits available."));

        // ==========================================
        // FINAL RESULTS
        // ==========================================

        System.out.println("\n==================================");
        System.out.println(" FINAL TEST RESULTS");
        System.out.println("==================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL EXIT AND LOCATION TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS NEED ATTENTION.");
        }
    }
}
