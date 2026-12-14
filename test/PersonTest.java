
public class PersonTest {
    public static void main(String[] args) {

        Location location = new Location("Station", "A train station.");
        Player player = new Player(location);

        Person person = new Scammer(
                "Kevin",
                "A student who is standing near the station."
        );

        System.out.println("Name: " + person.getName());
        System.out.println("Description: " + person.getDescription());
        System.out.println("Interaction: " + person.interact(player));
    }
}
