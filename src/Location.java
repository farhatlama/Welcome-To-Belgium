import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Location {
    private String name;
    private String description;
    private Map<String, Location> exits = new HashMap<>();
    private List<Item> items = new ArrayList<>();

    public Location(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }

    public void addExit(String dir, Location loc) {
        exits.put(dir.toLowerCase(), loc);
    }

    public Location getExit(String dir) {
        return exits.get(dir.toLowerCase());
    }

    public void addItem(Item i) {
        items.add(i);
    }

    public Item removeItem(String name) {
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name)) {
                items.remove(i);
                return i;
            }
        }
        return null;
    }

    public String describe() {
        String s = name + "\n" + description;
        if (!items.isEmpty()) {
            s += "\nYou see:";
            for (Item i : items) {
                s += "\n- " + i.getName();
            }
        }
        s += "\nExits: " + String.join(", ", exits.keySet());
        return s;
    }
}