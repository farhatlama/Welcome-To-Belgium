
import java.util.Scanner;

/**
 * Controls the Welcome to Belgium adventure game.
 */
public class Game {

    private static final int MAX_MOVES = 50;
    private static final int MOV_ENERGY = 3;
    private static final int WAIT_ENERGY = 10;
    private final Player player;
    private final CommandParser parser;
    private final Location goal;

    private int moves = 0;
    private boolean running = true;

    /**
     * Creates a new game using WorldBuilder.
     */
    public Game() {
        WorldBuilder world = new WorldBuilder();

        player = new Player(world.getStartLocation());
        world.giveStartingItems(player);

        goal = world.getGoalLocation();
        parser = new CommandParser();
    }

    /**
     * Handles a command entered by the player.
     *
     * @param command the parsed command
     */
    private void handle(Command command) {

        boolean counted = false;

        switch (command.getWord()) {
            case WAIT -> {
                counted = true;

                player.changeEnergy(-WAIT_ENERGY);

                System.out.println("You wait for a while and recover your patience.");
                System.out.println("You lost " + WAIT_ENERGY + " energy.");
            }

            case QUIT -> running = false;

            case UNKNOWN ->
                    System.out.println("Unknown command. Type HELP for commands.");

            case GO -> {
                counted = true;
                if (!command.hasTarget()) {
                    System.out.println("Go where?");
                } else {
                    Exit exit = player.getLocation().getExit(command.getTarget());

                    if (exit == null) {
                        System.out.println("That path is closed.");
                    } else if (!exit.canPass(player)) {
                        System.out.println("You need "
                                + exit.getRequiredItem() + " to go that way.");
                    } else {
                        Location next = exit.getDestination();
                        player.setLocation(next);
                        player.changeEnergy(-MOV_ENERGY);

                        System.out.println(next.describe());
                    }
                }
            }

            case LOOK -> {
                System.out.println(player.getLocation().describe());
                System.out.println("\nYour thoughts:");
                System.out.println(player.getLocation().getThought());

            }
            case THINK -> {
                System.out.println(player.getLocation().getThought());
            }

            case INVENTORY ->
                    System.out.println(player.getInventory().describe());

            case HELP -> showHelp();

            case TAKE -> {
                counted = true;
                if (!command.hasTarget()) {
                    System.out.println("Take what?");
                } else {
                    Item item = player.getLocation().removeItem(command.getTarget());

                    if (item == null) {
                        System.out.println("There is no "
                                + command.getTarget() + " here.");
                    } else {
                        player.getInventory().add(item);
                        System.out.println(item.getName()
                                + " was added to your inventory.");
                    }
                }
            }


            case DROP -> {
                counted = true;

                if (!command.hasTarget()) {
                    System.out.println("Drop what?");
                } else {
                    Item item = findItem(command.getTarget());

                    if (item == null) {
                        System.out.println("There is no "
                                + command.getTarget() + " in your inventory.");
                    } else if (!item.canDrop()) {
                        System.out.println("You cannot drop important documents.");
                    } else {
                        player.getInventory().remove(item.getName());
                        player.getLocation().addItem(item);

                        System.out.println(item.getName()
                                + " was dropped at this location.");
                    }
                }
            }


            case TALK -> {
                counted = true;
                if (!command.hasTarget()) {
                    System.out.println("Talk to whom?");
                } else {
                    Person person = findPerson(command.getTarget());

                    if (person == null) {
                        System.out.println("That person is not here.");
                    } else {
                        System.out.println(person.interact(player));
                    }
                }
            }

            case BUY -> {
                counted = true;
                if (!command.hasTarget()) {
                    System.out.println("Buy what?");
                } else {
                    Seller seller = findSeller(command.getTarget());

                    if (seller == null) {
                        System.out.println("No seller here sells "
                                + command.getTarget() + ".");
                    } else {
                        System.out.println(seller.buy(player));
                    }
                }
            }

            case USE -> {
                counted = true;
                if (!command.hasTarget()) {
                    System.out.println("Use what?");
                } else {
                    Item item = findItem(command.getTarget());

                    if (item == null) {
                        System.out.println("You don't have "
                                + command.getTarget() + ".");
                    } else {
                        System.out.println(item.use(player));
                    }
                }
            }
        }

        if (counted) {
            moves++;
        }

        if (running) {
            System.out.println("\nMoney: EUR " + player.getMoney());
            System.out.println("Energy: " + player.getEnergy());
            System.out.println("Moves remaining: " + (MAX_MOVES - moves));
        }
    }

    /**
     * Finds a person at the current location.
     */
    private Person findPerson(String name) {
        for (Person person : player.getLocation().getPeople()) {
            if (person.getName().equalsIgnoreCase(name.trim())) {
                return person;
            }
        }
        return null;
    }

    /**
     * Finds a seller who sells the requested item.
     */
    private Seller findSeller(String itemName) {
        for (Person person : player.getLocation().getPeople()) {
            if (person instanceof Seller seller && seller.sells(itemName)) {
                return seller;
            }
        }
        return null;
    }

    /**
     * Finds an item in the player's inventory.
     */
    private Item findItem(String name) {
        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equalsIgnoreCase(name.trim())) {
                return item;
            }
        }
        return null;
    }

    /**
     * Displays the available commands.
     */
    private void showHelp() {
        System.out.println("\nWelcome to Belgium - Commands");
        System.out.println("GO <direction>  - Move north, south, east or west");
        System.out.println("LOOK            - Describe your current location");
        System.out.println("TAKE <item>     - Pick up an item");
        System.out.println("DROP <item>     - Drop an item");
        System.out.println("TALK <person>   - Talk to someone");
        System.out.println("BUY <item>      - Buy an item from a seller");
        System.out.println("USE <item>      - Use an item in your inventory");
        System.out.println("INVENTORY       - Show your inventory");
        System.out.println("WAIT            - Wait and lose energy");
        System.out.println("THINK           - Show your thoughts");
        System.out.println("HELP            - Show this help");
        System.out.println("QUIT            - End the game");

        System.out.println("\nGO, TAKE, DROP, TALK, USE and WAIT each cost one move, even if they fail.");
        System.out.println("Walking costs " + MOV_ENERGY + " energy.");
        System.out.println("Maximum moves: " + MAX_MOVES);
    }
    /**
     * Starts the game loop.
     */
    public void play() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Belgium!");
        System.out.println(player.getLocation().describe());

        while (running && scanner.hasNextLine()) {
            System.out.print("> ");

            String input = scanner.nextLine();
            Command command = parser.parse(input);

            handle(command);
            checkEnd();
        }

        if (running) {
            running = false;
        }
    }

    /**
     * Checks whether the player has won or lost.
     */

    /**
     * Checks whether the player has won or lost.
     */
    private void checkEnd() {
        if (!running) {
            System.out.println("Thank you for playing the game.");
            return;
        }

        if (player.getLocation().equals(goal)) {
            System.out.println("You sit down just as the lecture starts. You made it!");
            running = false;
        } else if (player.getEnergy() <= 0) {
            System.out.println("You're too tired to go on. You book a flight home.");
            running = false;
        } else if (player.isBroke()) {
            System.out.println("You can't pay for anything anymore. You book a flight home.");
            running = false;
        } else if (moves >= MAX_MOVES) {
            System.out.println("You missed your first class.");
            running = false;
        }
    }

}
