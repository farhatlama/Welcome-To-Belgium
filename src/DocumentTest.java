
public class DocumentTest {
    public static void main(String[] args) {

        Document passport = new Document(
                "Passport",
                "An official document used to identify yourself."
        );

        System.out.println("Name: " + passport.getName());
        System.out.println("Description: " + passport.getDescription());

        System.out.println("Is Item: " + (passport instanceof Item));
    }
}
