package opums;

import java.util.Scanner;

/**
 * Interactive console driver for the One Piece Universe Management System.
 * Lets a user exercise every Module 1-3 functionality (add/view/modify/
 * delete characters, create/view/edit groups and manage membership,
 * register/view/assign Devil Fruits) through a text menu instead of a
 * fixed demo script. Like {@link Main}, this class is a driver only - it
 * contains no domain logic of its own and is not one of the graded
 * Module 1-3 classes.
 */
public class MenuDriver {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CharacterDatabase characterDb = new CharacterDatabase();
    private static final AffiliationDatabase affiliationDb = new AffiliationDatabase();
    private static final DevilFruitDatabase fruitDb = new DevilFruitDatabase();

    /**
     * Entry point. Runs the main menu loop until the user chooses to exit.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Welcome to OPUMS - One Piece Universe Management System ===");
        boolean running = true;
        while (running) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Character Database (Module 1)");
            System.out.println("2. Affiliation Database (Module 2)");
            System.out.println("3. Devil Fruit Database (Module 3)");
            System.out.println("0. Exit");
            switch (readInt("Choose an option: ")) {
                case 1 -> characterMenu();
                case 2 -> affiliationMenu();
                case 3 -> devilFruitMenu();
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    // ----------------------------------------------------------------
    // Module 1: Character Database menu
    // ----------------------------------------------------------------

    private static void characterMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- CHARACTER DATABASE ---");
            System.out.println("1. Add a new character");
            System.out.println("2. View a character");
            System.out.println("3. View all characters");
            System.out.println("4. Modify a character");
            System.out.println("5. Delete a character");
            System.out.println("6. Perform a character's duty");
            System.out.println("0. Back");
            switch (readInt("Choose an option: ")) {
                case 1 -> addCharacter();
                case 2 -> viewCharacter();
                case 3 -> characterDb.viewAllCharacters();
                case 4 -> modifyCharacter();
                case 5 -> deleteCharacter();
                case 6 -> performDuty();
                case 0 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addCharacter() {
        System.out.println("Character type: 1) Pirate  2) Marine  3) Pirate Hunter  4) Civilian");
        int type = readInt("Choose a type: ");
        String name = readLine("Name: ");
        String alias = readLine("Alias: ");
        String origin = readLine("Origin: ");
        String status = readLine("Status (Free/Captured/Dead): ");

        Character character = switch (type) {
            case 1 -> {
                double bounty = readDouble("Bounty: ");
                String role = readLine("Pirate role (e.g., Captain, Cook, Navigator): ");
                boolean captain = readBoolean("Is this pirate the captain?");
                yield new Pirate(name, alias, origin, status, bounty, role, captain);
            }
            case 2 -> {
                String rank = readLine("Rank: ");
                yield new Marine(name, alias, origin, status, rank);
            }
            case 3 -> {
                String combatStyle = readLine("Combat style: ");
                yield new PirateHunter(name, alias, origin, status, combatStyle);
            }
            case 4 -> {
                String profession = readLine("Profession: ");
                String residence = readLine("Residence: ");
                yield new Civilian(name, alias, origin, status, profession, residence);
            }
            default -> null;
        };

        if (character == null) {
            System.out.println("Invalid type. Character not created.");
            return;
        }

        double wallet = readDouble("Starting wallet (Berries): ");
        character.setWallet(wallet);

        characterDb.addCharacter(character);
        System.out.println("Character created with ID " + character.getCharacterId() + ".");
    }

    private static void viewCharacter() {
        int id = readInt("Enter character ID: ");
        Character c = characterDb.viewCharacter(id);
        if (c == null) {
            System.out.println("No character found with ID " + id + ".");
        } else {
            c.displayProfile();
        }
    }

    private static void modifyCharacter() {
        int id = readInt("Enter character ID to modify: ");
        Character c = characterDb.viewCharacter(id);
        if (c == null) {
            System.out.println("No character found with ID " + id + ".");
            return;
        }
        c.displayProfile();

        System.out.println("\nLeave a field blank to keep its current value.");
        String name = readLine("New name [" + c.getName() + "]: ");
        if (!name.isBlank()) c.setName(name);
        String alias = readLine("New alias [" + c.getAlias() + "]: ");
        if (!alias.isBlank()) c.setAlias(alias);
        String origin = readLine("New origin [" + c.getOrigin() + "]: ");
        if (!origin.isBlank()) c.setOrigin(origin);
        String status = readLine("New status [" + c.getStatus() + "]: ");
        if (!status.isBlank()) c.setStatus(status);
        String walletStr = readLine("New wallet [" + c.getWallet() + "]: ");
        if (!walletStr.isBlank()) {
            try {
                c.setWallet(Double.parseDouble(walletStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, wallet unchanged.");
            }
        }

        // Type-specific fields
        if (c instanceof Pirate p) {
            String bountyStr = readLine("New bounty [" + p.getBounty() + "]: ");
            if (!bountyStr.isBlank()) {
                try {
                    p.setBounty(Double.parseDouble(bountyStr));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number, bounty unchanged.");
                }
            }
            String role = readLine("New pirate role [" + p.getPirateRole() + "]: ");
            if (!role.isBlank()) p.setPirateRole(role);
        } else if (c instanceof Marine m) {
            String rank = readLine("New rank [" + m.getRank() + "]: ");
            if (!rank.isBlank()) m.promoteRank(rank);
        } else if (c instanceof PirateHunter h) {
            String style = readLine("New combat style [" + h.getCombatStyle() + "]: ");
            if (!style.isBlank()) h.setCombatStyle(style);
        } else if (c instanceof Civilian civ) {
            String profession = readLine("New profession [" + civ.getProfession() + "]: ");
            if (!profession.isBlank()) civ.setProfession(profession);
            String residence = readLine("New residence [" + civ.getResidence() + "]: ");
            if (!residence.isBlank()) civ.setResidence(residence);
        }

        System.out.println("\nUpdated profile:");
        c.displayProfile();
    }

    private static void deleteCharacter() {
        int id = readInt("Enter character ID to delete: ");
        boolean deleted = characterDb.deleteCharacter(id);
        System.out.println(deleted ? "Character deleted." : "No character found with that ID.");
    }

    private static void performDuty() {
        int id = readInt("Enter character ID: ");
        Character c = characterDb.viewCharacter(id);
        if (c == null) {
            System.out.println("No character found with ID " + id + ".");
        } else {
            c.performDuty();
        }
    }

    // ----------------------------------------------------------------
    // Module 2: Affiliation Database menu
    // ----------------------------------------------------------------

    private static void affiliationMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- AFFILIATION DATABASE ---");
            System.out.println("1. Create Pirate Crew");
            System.out.println("2. Create Marine Corps");
            System.out.println("3. View all groups");
            System.out.println("4. Edit a Pirate Crew's attributes");
            System.out.println("5. Edit a Marine Corps' attributes");
            System.out.println("6. Add a pirate to a crew");
            System.out.println("7. Remove a pirate from a crew");
            System.out.println("8. Add a marine to a corps");
            System.out.println("9. Remove a marine from a corps");
            System.out.println("0. Back");
            switch (readInt("Choose an option: ")) {
                case 1 -> createPirateCrew();
                case 2 -> createMarineCorps();
                case 3 -> affiliationDb.viewAllGroups();
                case 4 -> editPirateCrew();
                case 5 -> editMarineCorps();
                case 6 -> addPirateToCrew();
                case 7 -> removePirateFromCrew();
                case 8 -> addMarineToCorps();
                case 9 -> removeMarineFromCorps();
                case 0 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void createPirateCrew() {
        String crewName = readLine("Crew name: ");
        String shipName = readLine("Ship's name: ");
        String captainName = readLine("Captain's name: ");
        PirateCrew crew = affiliationDb.createPirateCrew(crewName, shipName, captainName);
        System.out.println("Pirate Crew created with ID " + crew.getCrewId() + ".");
    }

    private static void createMarineCorps() {
        String baseLocation = readLine("Base location: ");
        String commander = readLine("Corps commander: ");
        double funds = readDouble("Operational funds: ");
        MarineCorps corps = affiliationDb.createMarineCorps(baseLocation, commander, funds);
        System.out.println("Marine Corps created with ID " + corps.getCorpsId() + ".");
    }

    private static void editPirateCrew() {
        int id = readInt("Enter Pirate Crew ID: ");
        PirateCrew crew = affiliationDb.viewPirateCrew(id);
        if (crew == null) {
            System.out.println("No Pirate Crew found with ID " + id + ".");
            return;
        }
        crew.viewGroup();
        System.out.println("\nLeave a field blank to keep its current value.");
        String crewName = readLine("New crew name [" + crew.getCrewName() + "]: ");
        if (!crewName.isBlank()) crew.setCrewName(crewName);
        String shipName = readLine("New ship name [" + crew.getShipName() + "]: ");
        if (!shipName.isBlank()) crew.setShipName(shipName);
        String captainName = readLine("New captain name [" + crew.getCaptainName() + "]: ");
        if (!captainName.isBlank()) crew.setCaptainName(captainName);
        System.out.println("Updated.");
    }

    private static void editMarineCorps() {
        int id = readInt("Enter Marine Corps ID: ");
        MarineCorps corps = affiliationDb.viewMarineCorps(id);
        if (corps == null) {
            System.out.println("No Marine Corps found with ID " + id + ".");
            return;
        }
        corps.viewGroup();
        System.out.println("\nLeave a field blank to keep its current value.");
        String baseLocation = readLine("New base location [" + corps.getBaseLocation() + "]: ");
        if (!baseLocation.isBlank()) corps.setBaseLocation(baseLocation);
        String commander = readLine("New commander [" + corps.getCorpsCommander() + "]: ");
        if (!commander.isBlank()) corps.setCorpsCommander(commander);
        String fundsStr = readLine("New operational funds [" + corps.getOperationalFunds() + "]: ");
        if (!fundsStr.isBlank()) {
            try {
                corps.setOperationalFunds(Double.parseDouble(fundsStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, funds unchanged.");
            }
        }
        System.out.println("Updated.");
    }

    private static void addPirateToCrew() {
        int crewId = readInt("Enter Pirate Crew ID: ");
        PirateCrew crew = affiliationDb.viewPirateCrew(crewId);
        if (crew == null) {
            System.out.println("No Pirate Crew found with ID " + crewId + ".");
            return;
        }
        Pirate pirate = resolvePirate();
        if (pirate == null) return;
        boolean added = crew.addMember(pirate);
        System.out.println(added ? "Pirate added to the crew."
                : "Could not add pirate (already in a crew, or invalid).");
    }

    private static void removePirateFromCrew() {
        int crewId = readInt("Enter Pirate Crew ID: ");
        PirateCrew crew = affiliationDb.viewPirateCrew(crewId);
        if (crew == null) {
            System.out.println("No Pirate Crew found with ID " + crewId + ".");
            return;
        }
        Pirate pirate = resolvePirate();
        if (pirate == null) return;
        boolean removed = crew.removeMember(pirate);
        System.out.println(removed ? "Pirate removed from the crew."
                : "Pirate was not a member of that crew.");
    }

    private static void addMarineToCorps() {
        int corpsId = readInt("Enter Marine Corps ID: ");
        MarineCorps corps = affiliationDb.viewMarineCorps(corpsId);
        if (corps == null) {
            System.out.println("No Marine Corps found with ID " + corpsId + ".");
            return;
        }
        Marine marine = resolveMarine();
        if (marine == null) return;
        boolean added = corps.addMember(marine);
        System.out.println(added ? "Marine added to the corps."
                : "Could not add marine (already assigned, or invalid).");
    }

    private static void removeMarineFromCorps() {
        int corpsId = readInt("Enter Marine Corps ID: ");
        MarineCorps corps = affiliationDb.viewMarineCorps(corpsId);
        if (corps == null) {
            System.out.println("No Marine Corps found with ID " + corpsId + ".");
            return;
        }
        Marine marine = resolveMarine();
        if (marine == null) return;
        boolean removed = corps.removeMember(marine);
        System.out.println(removed ? "Marine removed from the corps."
                : "Marine was not a member of that corps.");
    }

    /** Looks up a character by ID and confirms it is a Pirate, printing an error otherwise. */
    private static Pirate resolvePirate() {
        int id = readInt("Enter Pirate's character ID: ");
        Character c = characterDb.viewCharacter(id);
        if (c instanceof Pirate p) return p;
        System.out.println("No Pirate found with ID " + id + ".");
        return null;
    }

    /** Looks up a character by ID and confirms it is a Marine, printing an error otherwise. */
    private static Marine resolveMarine() {
        int id = readInt("Enter Marine's character ID: ");
        Character c = characterDb.viewCharacter(id);
        if (c instanceof Marine m) return m;
        System.out.println("No Marine found with ID " + id + ".");
        return null;
    }

    // ----------------------------------------------------------------
    // Module 3: Devil Fruit Database menu
    // ----------------------------------------------------------------

    private static void devilFruitMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- DEVIL FRUIT DATABASE ---");
            System.out.println("1. Create a Devil Fruit");
            System.out.println("2. View a Devil Fruit");
            System.out.println("3. View all Devil Fruits");
            System.out.println("4. Assign a Devil Fruit to a new user");
            System.out.println("5. Release a Devil Fruit (character death)");
            System.out.println("0. Back");
            switch (readInt("Choose an option: ")) {
                case 1 -> createDevilFruit();
                case 2 -> viewDevilFruit();
                case 3 -> fruitDb.viewAllDevilFruits();
                case 4 -> assignDevilFruit();
                case 5 -> releaseDevilFruit();
                case 0 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void createDevilFruit() {
        String fruitName = readLine("Fruit name: ");
        String category = readLine("Category (Paramecia/Zoan/Logia): ");
        String ability = readLine("Primary ability: ");
        DevilFruit fruit = fruitDb.createDevilFruit(fruitName, category, ability);
        System.out.println("Devil Fruit created with ID " + fruit.getFruitId() + ".");
    }

    private static void viewDevilFruit() {
        int id = readInt("Enter Devil Fruit ID: ");
        DevilFruit fruit = fruitDb.viewDevilFruit(id);
        if (fruit == null) {
            System.out.println("No Devil Fruit found with ID " + id + ".");
        } else {
            fruit.displayProfile();
        }
    }

    private static void assignDevilFruit() {
        int fruitId = readInt("Enter Devil Fruit ID: ");
        DevilFruit fruit = fruitDb.viewDevilFruit(fruitId);
        if (fruit == null) {
            System.out.println("No Devil Fruit found with ID " + fruitId + ".");
            return;
        }
        int charId = readInt("Enter character ID to assign it to: ");
        Character c = characterDb.viewCharacter(charId);
        if (c == null) {
            System.out.println("No character found with ID " + charId + ".");
            return;
        }
        boolean assigned = fruit.assignToNewUser(c);
        System.out.println(assigned ? "Devil Fruit assigned."
                : "Could not assign (fruit already has an owner).");
    }

    private static void releaseDevilFruit() {
        int charId = readInt("Enter the ID of the character who died: ");
        Character c = characterDb.viewCharacter(charId);
        if (c == null) {
            System.out.println("No character found with ID " + charId + ".");
            return;
        }
        if (!"Dead".equals(c.getStatus())) {
            boolean markDead = readBoolean("Character is not marked Dead yet. Mark them Dead now?");
            if (markDead) c.setStatus("Dead");
        }
        boolean released = fruitDb.releaseFruitOnDeath(c);
        System.out.println(released ? "Devil Fruit released and reincarnation triggered."
                : "This character did not own a Devil Fruit.");
    }

    // ----------------------------------------------------------------
    // Input helpers
    // ----------------------------------------------------------------

    /** Reads a line of text, reprompting is not needed since any text is valid. */
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /** Reads an integer, reprompting until valid input is given. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Reads a double, reprompting until valid input is given. */
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    /** Reads a yes/no answer, reprompting until 'y' or 'n' is given. */
    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y")) return true;
            if (line.equals("n")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}
