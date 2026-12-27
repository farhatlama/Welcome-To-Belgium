import java.util.Scanner;
import java.util.Random;
/**
runs the game, reads what the player types, carries out each command and decides when the game ends
@author Lama Farhat
 */
public class Game{
    /**nb of moves the player has to reach the goal */
    private static final int MAX_MOVES = 50;
    /** energy lost each time the player moves */
    private static final int MOV_ENERGY = 3;
    /** energy lost each time the player waits */
    private static final int WAIT_ENERGY = 5;

    /** the player, their location, inventory, money and energy */
    private Player player;
    /** turns the input into commands*/
    private CommandParser parser;
    /**  the location the player has to reach to win the game */
    private Location goal ;
    /** number of moves so far, initially 0 */
    private int moves = 0;
    /** true while game is going on, changed to false when player wins, loses or quits */
    private boolean running = true;
    /** decides when train/metro lines go on strike*/
    private StrikeManager strikes;

    /**
    creates a new game, building the world and placing the player at the starting location
    player also has their starting location, and their goal gets set
     */
    public Game(){
        WorldBuilder world = new WorldBuilder();
        player = new Player(world.getStartLocation());
        parser = new CommandParser();
        strikes = new StrikeManager(world.getTransportExits(), new Random());
        world.giveStartingItems(player);
        goal = world.getGoalLocation();
    }

    /**
    checks if command has a target, and tells the player if it does not
    @param command -> the command the player typed as input
    @param question -> the question based on each case that shows the user what the target is missing, e.g: "go where?" where go is the command
    @return true -> if the command has a target, otherwise returns false
     */
    private boolean checkTarget(Command command, String question){
        if (!command.hasTarget()){
            System.out.println("You must enter a target, " + question);
            return false;
        }
        return true;
    }

    /**
    takes item from current location and places it in the inventory
    @param command -> the command, the target is the name of the item
    @return true -> if the action costs a move, false if no item was picked up
     */

    private boolean take (Command command){
        if (!checkTarget(command, "take what?")){
            return false;
        }

            Item item = player.getLocation().removeItem(command.getTarget());
            if (item == null){
                System.out.println("There is no " + command.getTarget() + " here");
                return true;
            }
            else{
                player.getInventory().add(item);
                System.out.println(item.getName() + " was added to your inventory");
                return true;
            }
        }

    /** Ends the game */
    private void quit(){
        running = false;
    }

    /**
    moves the player to the targeted location (through an exit)
    if the exit exists, player moves to targeted location, player loses energy

    @param command -> the command, the direction is the target , e.g: go north
    @return true -> if the action costs a move, false is no direction was given
    */

    private boolean go(Command command){
        if (!checkTarget(command, "go where?")){
            return false;
        }

            Direction direction = Direction.fromString(command.getTarget()); //checking if the input is one of the directions and converting it
            if (direction == null){
                System.out.println("That's not a direction. Try north, east, south or west. " );
                return false;
            }
            Exit exit = player.getLocation().getExit(direction);
            if (exit == null){
                System.out.println("That path is closed");
                return true;
            }
            else if (exit.isOnStrike()){
                System.out.println("The " + exit.getLineName() + " is on strike. You can wait it out.");
                return true;
            }
            else if(!exit.canPass(player)){
                System.out.println("You need a " + exit.getRequiredItem() + " to go that way");
                return true;
            }
            else{
                Location next = exit.getDestination();
                player.setLocation(next);
                player.changeEnergy(-MOV_ENERGY);
                System.out.println(next.describe());
                return true;
            }
        }

        /** prints the goal, rules, and list of commands */
    private void help(){
        System.out.println("Help");
        System.out.println("The goal is to get to your first class before you're out of energy, moves, or money");
        System.out.println("Going, taking, dropping, talking, buying, using and waiting each cost one move, even at a failed attempt.");
        System.out.println("Walking to places also tires you, making you lose " + MOV_ENERGY + " energy");
        System.out.println("Trains and metros sometimes go on strike. Waiting a few turns helps.");
        System.out.println("Commands:");
        System.out.println("go <direction>          direction options: north, east, south, and west. use this command to go in that direction");
        System.out.println("take <item>             pick up an item and add it to your inventory");
        System.out.println("drop <item>             put down an item you are carrying");
        System.out.println("talk <person>           talk to someone in your current location");
        System.out.println("buy <item>              buy an item from a seller");
        System.out.println("use <item>              use an item from your inventory");
        System.out.println("wait                    wait for a while, costs " + WAIT_ENERGY + "energy");
        System.out.println("think                   hear your own thoughts about this place");
        System.out.println("look                    describe where you are");
        System.out.println("inventory               list what you are carrying in your inventory");
        System.out.println("help                    shows this list");
        System.out.println("quit                    ends the game, your changes will not be saved");
    }

    /** prints description of current location */
    private void look(){
        System.out.println(player.getLocation().describe());
    }
    /** prints the items in the inventory */
    private void showInventory (){
        System.out.println(player.getInventory().describe());
    }

    /**
    moves item from ivnventory to current location. Not all items can be dropped, e.g: documents
    @param command -> the command, with the items name as the target
    @return -> true if the actio costs a move, false if no item was given
     */

    private boolean drop (Command command){
        if (!checkTarget(command, "drop what?")){
            return  false;
        }

            Item item = findItem(command.getTarget());
            if (item == null){
                System.out.println("There is no " + command.getTarget() + " in your inventory");
                return true;
            }
            else if(!item.canDrop()){
                System.out.println("You cannot drop important documents");
                return true;
            }
            else{
                player.getInventory().remove(item.getName());
                player.getLocation().addItem(item);
                System.out.println(item.getName() + " was removed from your inventory");
                return true;
            }
        }

        /**
        talks to a person in the current location
        @param command -> the command, with the persons name as the target
        @return true -> if actions costs a move, false if no person was given
         */
    private boolean talk(Command command) {
        if (!checkTarget(command, "talk to who?")){
            return  false;
        }

            Person person = findPerson(command.getTarget());
            if (person == null) {
                System.out.println("There is no " + command.getTarget() + " here");
                return true;
            } else {
                System.out.println(person.interact(player));
                return true;
            }
        }

    /**
    buys an item from a seller in the current location
    @param command -> the command with the items name as the target
    @return true -> if actions costs a move, false if no item was given

     */
    private boolean buy(Command command) {
        if (!checkTarget(command, "buy what?")){
            return  false;
        }

            Seller seller = findSeller(command.getTarget());
            if (seller == null){
                System.out.println("Nobody here sells " + command.getTarget());
                return true;
            }
            else {
                System.out.println(seller.buy(player));
                return true;
            }
        }


    /**
    uses an item from the inventory
    @param command -> the command with the items name as the target
    @return true -> if actions costs a move, false if item doesn't exist in inventory/cannot be used
     */
    private boolean use (Command command){
        if (!checkTarget(command, "use what?")){
            return  false;
        }

            Item item = findItem(command.getTarget());
            if (item == null){
                System.out.println("There is no " + command.getTarget() + " in your inventory");
                return true;
            }
            else{
                System.out.println(item.use(player));
                return true;
            }
        }


    /**
    waits for a while, costing energy
    @return -> always true since waiting costs a move
     */
    private boolean waitTurn() {   //since there is already a built in wait function in java
        player.changeEnergy(-WAIT_ENERGY);
        System.out.println("You wait for a while. You lost " + WAIT_ENERGY + "  energy");
        return true;
    }

    /**
    carries out a command, if command is counted as a move it counts it and prints the player's stats.
    @param command -> the command to carry out
     */

    private void handle(Command command){
        boolean counted = false;
        switch(command.getWord()){ //need to put what happens for each case in the CommandWord enum
            case QUIT -> {
                quit();
            }
            case UNKNOWN ->{
                System.out.println("Unknown command");
            }
            case GO -> {
                counted = go(command);

            }
            case HELP -> {
                help();

            }
            case LOOK ->{
                look();

            }
            case INVENTORY ->{
                showInventory();
            }
            case TAKE -> {
                counted = take(command);

            }
            case DROP -> {
                counted = drop(command);

            }
            case TALK -> {
                counted = talk(command);

            }

            case USE -> {
                counted = use(command);
            }
            case BUY -> {
                counted = buy(command);
            }
            case WAIT -> {
                counted = waitTurn(); //waiting costs a move

            }
            case THINK -> {
                System.out.println(player.getLocation().getThought());
            }



        }
        if (counted){
            moves++;
            String strikeNews = strikes.update();
            if (strikeNews != null){
                System.out.println(strikeNews);
            }
            System.out.println("Money: " + player.getMoney());
            System.out.println("Energy: " + player.getEnergy());
            System.out.println("Moves: " + moves + "/" + MAX_MOVES);
        }
    }
    /**
    finds a person in the current location using its name
    ignores upper and lower case, so it catches that its the same name even if the letters dont match in their cases

    @param name -> the person's name
    @return the person, or null if nobody has that name in the location
     */
    private Person findPerson(String name) {
        for (Person person : player.getLocation().getPeople()) {
            if (person.getName().equalsIgnoreCase(name)) {
                return person;
            }
        }
            return null;

    }
    /**
    finds an item present in the inventory by name, also ignoring the upper and lower case

    @param name -> the item's name
    @return -> the item, or null if its not present in the inventory
     */
    private  Item findItem(String name){ //looks in the inventory without removing the item
        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
    finds a seller in the current location that sells a specific item
    @param itemName -> the name of the item to buy
    @return -> the seller, or null if nobody sells it
     */
    private Seller findSeller(String itemName){ //finds a seller who sells that item
        for (Person person : player.getLocation().getPeople()) {
            if (person instanceof Seller seller && seller.sells(itemName)) {
                return seller;
            }
        }
        return null;
    }

    /**
    starts game and keeps reading the user input until game ends
     */
    public void play(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Belgium!");
        System.out.println(player.getLocation().describe());

        while(running){
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine();
            Command command = parser.parse(input);
            handle(command);
            checkEnd();
        }
    }

    /**
    ends the game with a loss and tells the player the reason
    @param reason -> the reason the player lost
     */
    private void lose(String reason){
        System.out.println(reason);
        System.out.println("You decide to go back home...at least you gave Belgium a try");
        running = false;
    }
    /**
    checks if the game is over: the win, the energy, the money and the moves
    if the player quit, just prints a goodbye
     */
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
            lose("You are exhausted and cannot continue the adventure");

        }
        else if(player.isBroke()){
            lose("You are out of money, you are too broke to continue");

        }
        else if(moves >= MAX_MOVES){
            lose("You ran out of time, class has already started");

        }
    }
}


































