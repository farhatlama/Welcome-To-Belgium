import java.util.Scanner;

public class Game{
    private static final int MAX_MOVES = 50; 
    private static final int MOV_ENERGY = 3;
    private static final int WAIT_ENERGY = 10;

    private Player player;
    private CommandParser parser;
    private Location goal ;
    private int moves = 0; //nb of moves so far, initially 0
    private boolean running = true;


    public Game(){  //build the world first, then put the player in the starting room
        WorldBuilder world = new WorldBuilder();
        player = new Player(world.getStartLocation());
        parser = new CommandParser();
        world.giveStartingItems(player);
        goal = world.getGoalLocation();
    }


    private boolean take (Command command){
        if (!command.hasTarget()){
            System.out.println("You must enter a target, take what?");
            return false;
        }
        else{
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

    }
    private void quit(){
        running = false;
    }

    private boolean go(Command command){
        if (!command.hasTarget()){
            System.out.println("You must enter a target, go where?");
            return false;
        }
        else{
            Exit exit = player.getLocation().getExit(command.getTarget());
            if (exit == null){
                System.out.println("That path is closed");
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
    }
    private void help(){
        System.out.println("Help");
        System.out.println("The goal is to get to your first class before you're out of energy, moves, or money");
        System.out.println("Going, taking, dropping, talking, buying, using and waiting each cost one move, even at a failed attempt.");
        System.out.println("Walking to places also tires you, making you lose " + MOV_ENERGY + " energy");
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
    private void look(){
        System.out.println(player.getLocation().describe());
    }
    private void showInventory (){
        System.out.println(player.getInventory().describe());
    }

    private boolean drop (Command command){
        if (!command.hasTarget()){
            System.out.println("You must enter a target, drop what?");
            return  false;
        }
        else{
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
    }
    private boolean talk(Comand command) {
        if (!command.hasTarget()) {
            System.out.println("You must enter a target, talk to who?");
            return  false;
        } else {
            Person person = findPerson(command.getTarget());
            if (person == null) {
                System.out.println("There is no " + command.getTarget() + " here");
                return true;
            } else {
                System.out.println(person.interact(player));
                return true;
            }
        }
    }
    private boolean buy(Command command) {
        if (!command.hasTarget()){
            System.out.println("You must enter a target, buy what?");
            return  false;
        }
        else{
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
    }

    private boolean use (Command command){
        if (!command.hasTarget()){
            System.out.println("You must enter a target, use what?");
            return  false;
        }
        else{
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
    }

    private boolean waitTurn() {   //since there is alrdy a built in wait function in java
        player.changeEnergy(-WAIT_ENERGY);
        System.out.println("You wait for a while. You lost " + WAIT_ENERGY + " energy");
        return true;
    }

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


































