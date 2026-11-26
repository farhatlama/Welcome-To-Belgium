
/*public class Game1 {
    private static final int MAX_MOVES = 50;
    private static final int MOVE_ENERGY =5; //energy lost per move
    Player player;
    CommandParser parser;
    Location goal;
    int moves; //nb of moves so far
    boolean running;
    Command target;

    public Game() {
        Location current = player.getLocation();
        Location next = ExitRoom();
        System.out.println("Current location: " + current);
        System.out.println(current.describe());
        moves =+ moves;
        System.out.println("Current moves: " + moves);

    }
      private Location ExitRoom(){
          Location current = player.getLocation();

          if (current.getExit(String.valueOf(target)) != null){
              return player.setLocation(current.getExit(String.valueOf(target));
              return player.changeEnergy(-MOVE_ENERGY);

        }
          return null;
    }

    private boolean CheckEnd(){
        if (Location current.equals(goal) || energy.equals(MIN_Energy) || moves.equals(MAX_MOVES){
            return true;
        }
        return false;

    }

}
*/
//ignore this, I will fix it


import java.util.Scanner;

public class Game{
    private static final int MAX_MOVES = 50;
    private static final int MOV_ENERGY = 5;

    private Player player;
    private CommandParser parser;
    private Location goal ;
    private int moves = 0; //nb of moves so far, initially 0
    private boolean running = true;


    public Game(){  //the player needs a starting room, so before creating a player we need to createworld()
        Location start = createWorld(); //builfing the world, and then creating the player and putting him in the starting location
        player = new Player(start);
        parser = new CommandParser();
    }
    private Location createWorld(){ //to create the world, we need to make the rooms, connect them, put items, set goal and return the start
        Location airport = new Location("Airport", "You just landed in the Brussel's airport.");
        Location station = new Location("Train Station", "Trains to Etterbek leaves from here");
        Location campus = new Location("Campus", "Your first class is about to start.");

        airport.addExit("north", station);
        station.addExit("south", airport);
        station.addExit("east", campus);
        campus.addExit("west", station);

        airport.addItem(new Item("Passport", "Your passport."));
        station.addItem(new Item ("Ticket", "A train ticket."));

        goal = campus;
        return airport; //since airport is the starting location
    }
    private void handle(Command command){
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
                    Location next = player.getLocation().getExit(command.getTarget());
                    if (next == null){
                        System.out.println("That path is closed");
                    }
                    else{
                        player.setLocation(next);
                        player.changeEnergy(-MOV_ENERGY);
                        System.out.println(next.describe());
                        //maybe I should also include the amount of energy and moves left, or find a different way/place to display it
                    }
                }
            }
            case HELP -> {
                System.out.println("Help");
                System.out.println("The goal is to get to your first class before you're out of energy, moves, or money");
                System.out.println("Commands:");
                System.out.println("go <direction>          direction options: north, east, south, and west. use this command to go in that direction");
                System.out.println("take <item>             pick up an item and add it to your inventory");
                System.out.println("drop <item>             put down an item you are carrying");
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
                    }
                    else{
                        player.getInventory().add(item);
                        System.out.println(item.getName() + " was added to your inventory");
                    }
                }
            }
            case DROP -> {
                if (!command.hasTarget()){
                    System.out.println("You must enter a target, drop what?");
                }
                else{
                    Item item = player.getInventory().remove(command.getTarget());
                    if (item == null){
                        System.out.println("There is no " + command.getTarget() + " in your inventory");
                    }
                    else{
                        player.getLocation().addItem(item);
                        System.out.println(item.getName() + " was removed from your inventory");
                    }
                }
            }
            default ->{
                System.out.println("Not known yet");
            }

        }
    }
    public void play(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Belgium!");
        System.out.println(player.getLocation().describe());

        while(running){
            System.out.print(" > ");
            String command = scanner.nextLine();
            Command cmd = parser.parse(command);
            handle(cmd);
            checkEnd();
        }
    }

    private void checkEnd(){

    }
}


































