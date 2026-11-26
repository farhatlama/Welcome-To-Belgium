public class Player {
    private static final int MAX_ENERGY = 100;
    private static final int START_MONEY = 100;

    //the player has its current location, inventory, money and energy. Money and energy change based on the decision of the player. Some actions taken requires energy and money, and some don't

    private Location current; //the current location of the player
    private Inventory inventory = new Inventory();
    private int money = START_MONEY;
    private int energy = MAX_ENERGY;

    public Player(Location start) {
        current = start;
    }

    public Location getLocation() {
        return current;
    }
    public void setLocation(Location loc) {
        current = loc;
    }
    public Inventory getInventory() {
        return inventory;
    }
    public int getMoney() {
        return money;
    }
    public int getEnergy() {
        return energy;
    }

    public void changeEnergy(int amount) {
        energy = Math.min(energy + amount, MAX_ENERGY); //energy can be added but its capped at Max Energy
    }

    public boolean spend(int amount) {
        if (amount > money) {
            return false;
        }
        money -= amount;
        return true;
    }
}