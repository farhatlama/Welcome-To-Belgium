import java.util.Scanner;

public class Game{
    private static final int MAX_MOVES = 50; //put it as 10 for now since the game is in a very basic version
    private static final int MOV_ENERGY = 5;
    private static final int WAIT_ENERGY = 10;

    private Player player;
    private CommandParser parser;
    private Location goal ;
    private int moves = 0; //nb of moves so far, initially 0
    private boolean running = true;


    public Game(){  //the player needs a starting room, so before creating a player we need to createworld()
        WorldBuilder world = new WorldBuilder();
        player = new Player(world.getStartLocation());
        parser = new CommandParser();
        world.giveStartingItems(player);
        goal = world.getGoalLocation();
    }

    private Location createWorld(){ //to create the world, we need to make the rooms, connect them, put items, set goal and return the start
        Location airport = new Location("Airport", "You just landed in Brussels airport.");
        Location station = new Location("Train Station", "Trains to Etterbeek leave from here");
        Location campus = new Location("Campus", "Your first class is about to start.");

        airport.addExit("north", station);
        station.addExit("south", airport);
        station.addExit("east", campus, "Ticket");
        campus.addExit("west", station);

        airport.addItem(new Item("Passport", "Your passport."));
        station.addItem(new Item ("Ticket", "A train ticket."));

        goal = campus;
        return airport; //since airport is the starting location
    }
    private void handle(Command command){
        boolean counted = false;
        switch(command.getWord()){ //need to put what happens for each case in the CommandWord enum
            case QUIT -> {
                running = false;
            }
            case UNKNOWN ->{
                System.out.println("Unknown command");
            }
            case GO -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, go where?");
                }
                else{
                    Exit exit = player.getLocation().getExit(command.getTarget());
                    if (exit == null){
                        System.out.println("That path is closed");
                        counted = true;
                    }
                    else if(!exit.canPass(player)){
                        System.out.println("You need a " + exit.getRequiredItem() + " to go that way");
                        counted = true;
                    }
                    else{
                        Location next = exit.getDestination();
                        player.setLocation(next);
                        player.changeEnergy(-MOV_ENERGY);
                        System.out.println(next.describe());
                        counted = true;
                    }
                }
            }
            case HELP -> {
                System.out.println("Help");
                System.out.println("The goal is to get to your first class before you're out of energy, moves, or money");
                System.out.println("Going, taking,dropping,talking, buying, using and waiting each cost one move, even at a failed attempt.");
                System.out.println("Walking to places also tires you, making you lose " + MOV_ENERGY + " energy");
                System.out.println("Commands:");
                System.out.println("go <direction>          direction options: north, east, south, and west. use this command to go in that direction");
                System.out.println("take <item>             pick up an item and add it to your inventory");
                System.out.println("drop <item>             put down an item you are carrying");
                System.out.println("talk <person>           talk to someone in your current location");
                System.out.println("buy <item>              buy an item from a seller");
                System.out.println("use <item>              use an item from your inventory");
                System.out.println("wait                    wait for a while, costs " + WAIT_ENERGY + "energy");
                System.out.println("think                   hear your own thoughs about this place");
                System.out.println("look                    describe where you are");
                System.out.println("inventory               list what you are carrying in your inventory");
                System.out.println("help                    shows this list");
                System.out.println("quit                    ends the game, your changes will not be saved");
            }
            case LOOK ->{
                System.out.println(player.getLocation().describe());
            }
            case INVENTORY ->{
                System.out.println(player.getInventory().describe());
            }
            case TAKE -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, take what?");
                }
                else{
                    Item item = player.getLocation().removeItem(command.getTarget());
                    if (item == null){
                        System.out.println("There is no " + command.getTarget() + " here");
                        counted = true;
                    }
                    else{
                        player.getInventory().add(item);
                        System.out.println(item.getName() + " was added to your inventory");
                        counted = true;
                    }
                }
            }
            case DROP -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, drop what?");
                }
                else{
                    Item item = findItem(command.getTarget());
                    if (item == null){
                        System.out.println("There is no " + command.getTarget() + " in your inventory");
                        counted = true;
                    }
                    else if(!item.canDrop()){
                        System.out.println("You cannot drop important documents");
                        counted = true;
                        }
                        else{
                            player.getInventory().remove(item.getName());
                            player.getLocation().addItem(item);
                            System.out.println(item.getName() + " was removed from your inventory");
                            counted = true;
                        }
                }
            }
            case TALK -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, talk to who?");
                }
                else{
                    Person person = findPerson(command.getTarget());
                    if (person == null){
                        System.out.println("There is no " + command.getTarget() + " here");
                        counted = true;
                    }
                    else{
                        System.out.println(person.interact(player));
                        counted = true;
                    }
                }
            }
            case BUY -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, buy what?");
                }
                else{
                    Seller seller = findSeller(command.getTarget());
                    if (seller == null){
                        System.out.println("Nobody here sells " + command.getTarget());
                        counted = true;
                    }
                    else {
                        System.out.println(seller.buy(player));
                        counted = true;
                    }
                }
            }
            case USE -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, use what?");
                }
                else{
                    Item item = findItem(command.getTarget());
                    if (item == null){
                        System.out.println("There is no " + command.getTarget() + " in your inventory");
                        counted = true;
                    }
                    else{
                        System.out.println(item.use(player));
                        counted = true;
                    }
                }
            }
            case WAIT -> {
                player.changeEnergy(-WAIT_ENERGY);
                System.out.println("You wait for a while. You lost" + WAIT_ENERGY + " energy");
                counted = true;
            }
            case THINK -> {
                System.out.println(player.getLocation().getThought());
            }

            default ->{
                System.out.println("Not known yet");
            }

        }
        if (counted){
            moves++;
            System.out.println("Money: " + player.getMoney());
            System.out.println("Energy: " + player.getEnergy());
            System.out.println("Moves: " + moves + "/" + MAX_MOVES);
        }
    }
    private Person findPerson(String name) { //looks for someone with that name in the current location
        for (Person p : player.getLocation().getPeople()) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
            return null;

    }
    private  Item findItem(String name){ //lookd in the inventory without removing the item
        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    private Seller findSeller(String itemName){ //finds a seller who sells that item
        for (Person p : player.getLocation().getPeople()) {
            if (p instanceof Seller s && s.sells(itemName)) {
                return s;
            }
        }
        return null;
    }

    public void play(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Belgium!");
        System.out.println(player.getLocation().describe());

        while(running){
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String command = scanner.nextLine();
            Command cmd = parser.parse(command);
            handle(cmd);
            checkEnd();
        }
    }

    private void checkEnd(){
        if (!running){
            System.out.println("Thank you for playing the game");
            return;
        }

        if (player.getLocation().equals(goal)){
            System.out.println("Congratulations! You got to your class!");
            System.out.println("Thank you for playing the game.");
            System.out.println("and, Welcome to Belgium!");
            running = false;
        }
        else if (player.getEnergy() <= 0){
            System.out.println("You are exhausted and cannot continue the adventure");
            System.out.println("You decide to go back home...at least you gave Belgium a try");
            running = false;
        }
        else if(player.isBroke()){
            System.out.println("You are out of money, you are too broke to continue");
            System.out.println("You decide to go back home...at least you gave Belgium a try");
            running = false;
        }
        else if(moves >= MAX_MOVES){
            System.out.println("You ran out of time, class has already started");
            System.out.println("You decide to go back home...at least you gave Belgium a try");
            running = false;
        }
    }
}


































