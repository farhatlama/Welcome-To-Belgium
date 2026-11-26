import java.util.*;

public class Location {
    private String name;
    private String description;
    private Map<String, Exit> exits = new HashMap<>();
    private List<Item> items = new ArrayList<>();

    public Location(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }

    public void addExit(String dir, Location loc) {
        addExit(dir, loc, null);
    }

    public void addExit(String dir, Location loc, String requiredItem) {
        exits.put(dir.toLowerCase(), new Exit(loc, requiredItem));
    }

    public Exit getExit(String dir) {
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