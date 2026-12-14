import java.util.List;
import java.util.Random;

/**
 * decides when train and metro go on strike, and when strike ends
 * only one line is on a strike at a time
 *
 * @author Lama Farhat
 */

public class StrikeManager {
    /**
     * chances that a strike starts after a move
     */
    private static final double STRIKE_CHANCE = 0.1;
    /** how many moves a strike lasts*/
    private static final int STRIKE_LENGTH = 3;
    /** the train and metro exits that can go on strike
     */
    private List<Exit> transportExits;
    /** gives random number that decide when and where strike happens */
    private Random random;
    /** the exit on strike, null if there is no strike*/
    private Exit striking = null;


    /**
     * creates strike manager for the given transport exits
     * @param transportExits -> train/metro exists that go on strike
     * @param random -> where the random numbers come from
     *
     */
    public  StrikeManager(List<Exit> transportExits, Random random)
    {
        this.transportExits = transportExits;
        this.random = random;
    }

    /**
     * called once after every move that counts
     * counts the current strike down or starts a new one if conditions apply
     *
     * @return -> a message for the player when a strike starts or ends, null if nothing changed
     */
    public String update(){
        if (striking != null){
            striking.tick();
            if(!striking.isOnStrike()){
                String message = "The strike is over, the " + striking.getLineName() + " is running again.";
                striking = null;
                return message;
            }
            return null;
        }
        if (!transportExits.isEmpty() && random.nextDouble() < STRIKE_CHANCE){ //if list is not empty (just in case something went wrong) and we have a random decimal between 0 and 1 that is less than 0.1
            //since we can get a random number between 0 and 1 below 0.1 10% of the time
            int count = transportExits.size(); //how many exits there are
            int position = random.nextInt(count); // random number between 0 to count-1
            striking = transportExits.get(position); // get exit at that position
            striking.startStrike(STRIKE_LENGTH); //starts strike
            return "Warning! The " + striking.getLineName() + " is on strike!";
        }
        return null;
    }

}
