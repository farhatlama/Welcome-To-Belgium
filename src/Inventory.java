import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> items = new ArrayList<>();

    public void add(Item i) {
        items.add(i);
    }

    public Item remove(String name) {
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name)) {
                items.remove(i);
                return i;
            }
        }
        return null;
    }

    public boolean has(String name) {
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public String describe() {
        if (items.isEmpty()) {
            return "You're not carrying anything.";
        }
        String s = "You have:";
        for (Item i : items) {
            s += "\n- " + i.getName();
        }
        return s;
    }

}