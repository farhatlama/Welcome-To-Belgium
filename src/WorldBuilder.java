
import java.util.ArrayList;
import java.util.List;

/**
 * Builds the locations, exits, items and people
 * that make up the game world.
 */
public class WorldBuilder {

    /** Train ticket price in euros. */
    private static final int TRAIN_TICKET_PRICE = 10;

    /** MOBIB card price in euros. */
    private static final int MOBIB_PRICE = 15;

    /** Energy restored by a waffle. */
    private static final int WAFFLE_ENERGY = 20;

    /** Items added to a new player's inventory. */
    private final List<Item> startingItems = new ArrayList<>();

    /** Player's starting location. */
    private Location arrivalsHall;

    /** Location where the player exchanges a passport for a suitcase. */
    private Location baggageDesk;

    /** Airport train platform. */
    private Location airportPlatform;

    /** Central station connecting the airport, metro, bank, and shop. */
    private Location brusselsCentral;

    /** Office where the player obtains a residence card. */
    private Location communeOffice;

    /** Location where the player obtains a bank card. */
    private Location bank;

    /** Shop where the player can buy waffles. */
    private Location nightShop;

    /** Location where the player buys a MOBIB card. */
    private Location metroStation;

    /** Location where the player obtains a rental contract. */
    private Location studentFlat;

    /** University campus leading to the lecture hall. */
    private Location campus;

    /** Goal location the player must reach to complete the game. */
    private Location lectureHall;

    /**
     * Creates the game world and all its locations.
     */

    public WorldBuilder() {

        arrivalsHall = new Location(
                "Arrivals Hall",
                "You have just arrived in Belgium.",
                "New country, new university, and already I am wondering where my luggage is!"
        );

        baggageDesk = new Location(
                "Baggage Desk",
                "A desk where passengers can collect their luggage.",
                "Hopefully the baggage clerk can solve my first problem in Belgium."
        );

        airportPlatform = new Location(
                "Airport Platform",
                "The platform where you can catch a train.",
                "I need a train ticket before I can reach Brussels Central."
        );

        brusselsCentral = new Location(
                "Brussels Central",
                "A busy railway station in the heart of Brussels.",
                "So many people! I hope I can find my way around this city."
        );

        communeOffice = new Location(
                "Commune Office",
                "The office where you register your residence.",
                "I need a rental contract before I can get my residence card."
        );

        bank = new Location(
                "Bank",
                "A bank where you can open a Belgian account.",
                "Opening a bank account sounds easy. Why does everyone need another document?"
        );

        nightShop = new Location(
                "Night Shop",
                "A small shop selling food and drinks.",
                "Maybe someone here knows how international students manage all this paperwork."
        );

        metroStation = new Location(
                "Metro Station",
                "A metro station connecting different parts of Brussels.",
                "I hope the metro is running. A strike would be the last thing I need!"
        );

        studentFlat = new Location(
                "Student Flat",
                "A place where you can arrange your accommodation.",
                "Finding a room is difficult enough. Now I need a rental contract too!"
        );

        campus = new Location(
                "Campus",
                "Your university campus.",
                "I am finally at the university. I still need my residence card before class!"
        );

        lectureHall = new Location(
                "Lecture Hall",
                "Your first lecture is about to begin!",
                "I made it! Now I can finally attend my first lecture in Belgium."
        );

        // Build the world
        connectLocations();
        createItems();
        createPeople();
        createStartingItems();
    }
    /**
     * Connects all locations in the game world.
     */
    private void connectLocations() {

        arrivalsHall.addExit(Direction.EAST, baggageDesk);
        arrivalsHall.addExit(Direction.SOUTH, airportPlatform, "Suitcase");

        baggageDesk.addExit(Direction.WEST, arrivalsHall);

        airportPlatform.addExit(Direction.NORTH, arrivalsHall);
        airportPlatform.addExit(
                Direction.SOUTH, brusselsCentral,
                "Train Ticket", "Train to Brussels");

        brusselsCentral.addExit(Direction.NORTH, communeOffice);
        brusselsCentral.addExit(Direction.EAST, bank);
        brusselsCentral.addExit(Direction.SOUTH, metroStation);
        brusselsCentral.addExit(Direction.WEST, nightShop);

        communeOffice.addExit(Direction.SOUTH, brusselsCentral);
        bank.addExit(Direction.WEST, brusselsCentral);
        nightShop.addExit(Direction.EAST, brusselsCentral);

        metroStation.addExit(Direction.NORTH, brusselsCentral);
        metroStation.addExit(
                Direction.EAST, studentFlat,
                "MOBIB", "Metro to the Student Flat");
        metroStation.addExit(
                Direction.SOUTH, campus,
                "MOBIB", "Metro to the Campus");

        studentFlat.addExit(Direction.WEST, metroStation);

        campus.addExit(Direction.NORTH, metroStation);
        campus.addExit(Direction.EAST, lectureHall, "Residence Card");


    }



    /**
     * Creates items and places them in their starting locations.
     */
    private void createItems() {

        // Flyer found at Brussels Central
        Document flyer = new Document(
                "Flyer",
                "A suspicious advertisement from Kevin. "
                        + "He promises a cheap studio, but payment must be made in cash. "
                        + "There is no proper address, and the phone number is unusually short."
        );
        brusselsCentral.addItem(flyer);
    }

    /**
     * Creates the people and places them in the game world.
     */
    private void createPeople() {

        // Items exchanged with officials
        Item suitcase = new Document(
                "Suitcase",
                "Your collected luggage."
        );

        Item attestation = new Document(
                "Attestation",
                "Your university registration attestation."
        );

        Item bankCard = new Document(
                "Bank Card",
                "Your Belgian bank card."
        );

        Item rentalContract = new Document(
                "Rental Contract",
                "Your accommodation rental contract."
        );

        Item residenceCard = new Document(
                "Residence Card",
                "Your Belgian residence card."
        );

        // Officials
        Official baggageClerk = new Official(
                "Baggage Clerk",
                "Please show me your passport to collect your suitcase.",
                "Passport",
                suitcase
        );

        Official internationalOfficer = new Official(
                "International Officer",
                "I can help you obtain your university attestation.",
                "Acceptance Letter",
                attestation
        );

        Official banker = new Official(
                "Banker",
                "I need your university attestation.",
                "Attestation",
                bankCard
        );

        Official landlady = new Official(
                "Landlady",
                "I need your bank card before arranging your rental contract.",
                "Bank Card",
                rentalContract
        );

        Official communeClerk = new Official(
                "Commune Clerk",
                "Please show me your rental contract.",
                "Rental Contract",
                residenceCard
        );

        // Items sold by sellers
        Item trainTicket = new Pass(
                "Train Ticket",
                "A ticket for travelling by train.",
                "Brussels Central"
        );

        Item mobibCard = new Pass(
                "MOBIB",
                "A card for travelling by metro.",
                "Metro"
        );

        Item waffle = new Consumable(
                "Waffle",
                "A Belgian waffle that restores " + WAFFLE_ENERGY + " energy.",
                WAFFLE_ENERGY
        );

        // Sellers
        Seller airportTicketMachine = new Seller(
                "Airport Ticket Machine",
                "Buy a train ticket for EUR " + TRAIN_TICKET_PRICE + ".",
                "Airport Ticket Machine",
                trainTicket,
                TRAIN_TICKET_PRICE
        );

        Seller metroTicketMachine = new Seller(
                "Metro Ticket Machine",
                "Buy a MOBIB card for EUR " + MOBIB_PRICE + ".",
                "Metro Ticket Machine",
                mobibCard,
                MOBIB_PRICE
        );

        Seller shopOwner = new Seller(
                "Shop Owner",
                "I sell Belgian waffles.",
                "Brussels Night Shop",
                waffle,
                GameEconomy.CHEAPEST_ITEM_PRICE
        );

        // Helper
        Helper studentHelper = new Helper(
                "Student",
                "I have already completed my registration."
        );

        // Scammer
        Scammer kevin = new Scammer(
                "Kevin",
                "A suspicious man offering a cheap studio."
        );

        // Place people in their respective locations
        baggageDesk.addPerson(baggageClerk);
        campus.addPerson(internationalOfficer);
        bank.addPerson(banker);
        studentFlat.addPerson(landlady);
        communeOffice.addPerson(communeClerk);

        airportPlatform.addPerson(airportTicketMachine);
        metroStation.addPerson(metroTicketMachine);

        nightShop.addPerson(shopOwner);
        nightShop.addPerson(studentHelper);

        brusselsCentral.addPerson(kevin);
    }

    /**
     * Creates the items the player starts with.
     */
    private void createStartingItems() {

        Item passport = new Document(
                "Passport",
                "Your official passport."
        );

        Item acceptanceLetter = new Document(
                "Acceptance Letter",
                "Your university acceptance letter."
        );

        startingItems.add(passport);
        startingItems.add(acceptanceLetter);
    }

    /**
     * Returns the starting items.
     *
     * @return a copy of the starting items list
     */
    public List<Item> getStartingItems() {
        return new ArrayList<>(startingItems);
    }


    /**
     * Adds the starting items to a player's inventory.
     *
     * @param player the player receiving the items
     * @throws IllegalArgumentException if player is null
     */
    public void giveStartingItems(Player player) {

        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        for (Item item : startingItems) {
            if (!player.getInventory().has(item.getName())) {
                player.getInventory().add(item);
            }
        }

        player.reserveFundsFor(
                "MOBIB", MOBIB_PRICE, "Train Ticket", TRAIN_TICKET_PRICE);
    }


    /**
     * Returns the starting location of the game.
     *
     * @return Arrivals Hall
     */
    public Location getStartLocation() {
        return arrivalsHall;
    }

    /**
     * Returns the winning location of the game.
     *
     * @return Lecture Hall
     */
    public Location getGoalLocation() {
        return lectureHall;
    }


    /**
     * Returns the baggage desk location.
     *
     * @return the baggage desk
     */
    public Location getBaggageDesk() {
        return baggageDesk;
    }

    /**
     * Returns the airport platform location.
     *
     * @return the airport platform
     */
    public Location getAirportPlatform() {
        return airportPlatform;
    }

    /**
     * Returns the central Brussels train station.
     *
     * @return Brussels Central
     */
    public Location getBrusselsCentral() {
        return brusselsCentral;
    }

    /**
     * Returns the commune office location.
     *
     * @return the commune office
     */
    public Location getCommuneOffice() {
        return communeOffice;
    }

    /**
     * Returns the bank location.
     *
     * @return the bank
     */
    public Location getBank() {
        return bank;
    }

    /**
     * Returns the night shop location.
     *
     * @return the night shop
     */
    public Location getNightShop() {
        return nightShop;
    }

    /**
     * Returns the metro station location.
     *
     * @return the metro station
     */
    public Location getMetroStation() {
        return metroStation;
    }

    /**
     * Returns the student flat location.
     *
     * @return the student flat
     */
    public Location getStudentFlat() {
        return studentFlat;
    }

    /**
     * Returns the campus location.
     *
     * @return the campus
     */
    public Location getCampus() {
        return campus;
    }

    /**
     * Returns the train and metro exits to know which exists can go on strike
     * @return the list of transport exits
     */

    public List<Exit> getTransportExits() {
        List<Exit> transportExits = new ArrayList<>();
        transportExits.add(airportPlatform.getExit(Direction.SOUTH));
        transportExits.add(metroStation.getExit(Direction.EAST));
        transportExits.add(metroStation.getExit(Direction.SOUTH));
        return transportExits;
    }
}

