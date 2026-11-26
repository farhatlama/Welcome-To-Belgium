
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
    public Location createWorld(){ //to create the world, we need to make the rooms, connect them, put items, set goal and return the start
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
    public void handle(Command command){
        switch(command.getWord()){
            case QUIT -> {
                running = false;
            }
            case UNKNOWN ->{
                System.out.println("Unknown command");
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


































