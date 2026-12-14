
public class PassTest {
    public static void main(String[] args) {

        Pass ticket = new Pass(
                "Train Ticket",
                "A ticket for travelling to Etterbeek.",
                "Etterbeek"
        );

        System.out.println("Name: " + ticket.getName());
        System.out.println("Description: " + ticket.getDescription());
        System.out.println("Access: " + ticket.getAccess());

        System.out.println("Can access Etterbeek: "
                + ticket.allowsAccess("Etterbeek"));

        System.out.println("Can access Brussels: "
                + ticket.allowsAccess("Brussels"));
    }
}
