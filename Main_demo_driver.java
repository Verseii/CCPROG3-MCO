package opums;

/**
 * Demo/driver class for the One Piece Universe Management System (OPUMS).
 * Exercises Modules 1-3 end to end: creating characters, organizing them
 * into crews/corps, and registering & assigning Devil Fruits. This class
 * is for screen-output demonstration only and contains no domain logic of
 * its own.
 */
public class Main_demo_driver {

    /**
     * Entry point. Builds a small sample universe and prints its state to
     * the console.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        CharacterDatabase characterDb = new CharacterDatabase();
        AffiliationDatabase affiliationDb = new AffiliationDatabase();
        DevilFruitDatabase fruitDb = new DevilFruitDatabase();

        // Module 1: create characters
        Pirate luffy = new Pirate("Luffy", "Straw Hat", "East Blue", "Free", 3000000000.0, "Captain", true);
        Pirate sanji = new Pirate("Sanji", "Black Leg", "North Blue", "Free", 1032000000.0, "Cook", false);
        Marine smoker = new Marine("Smoker", "White Hunter", "Loguetown", "Free", "Vice Admiral");
        PirateHunter zoro = new PirateHunter("Roronoa Zoro", "Pirate Hunter", "East Blue", "Free", "Three-Sword Style");
        Civilian kaya = new Civilian("Kaya", "", "Syrup Village", "Free", "Landowner", "Syrup Village");

        characterDb.addCharacter(luffy);
        characterDb.addCharacter(sanji);
        characterDb.addCharacter(smoker);
        characterDb.addCharacter(zoro);
        characterDb.addCharacter(kaya);

        System.out.println("=========== MODULE 1: VALIDATION DEMO ===========");
        System.out.println("Luffy's bounty before rejected update: " + luffy.getBounty());
        luffy.setBounty(-500);
        System.out.println("Attempted setBounty(-500) -> rejected. Bounty is still: " + luffy.getBounty());

        System.out.println("Luffy's status before rejected update: " + luffy.getStatus());
        luffy.setStatus("Retired");
        System.out.println("Attempted setStatus(\"Retired\") -> invalid, rejected. Status is still: " + luffy.getStatus());

        System.out.println("Modifying Sanji's bounty to 1050000000...");
        sanji.setBounty(1050000000.0);
        System.out.println("Sanji's bounty is now: " + sanji.getBounty());

        int zoroId = zoro.getCharacterId();
        System.out.println("Deleting character ID " + zoroId + " (Zoro)...");
        characterDb.deleteCharacter(zoroId);
        System.out.println("viewCharacter(" + zoroId + ") after delete -> " + characterDb.viewCharacter(zoroId));
        System.out.println();

        // Module 2: create groups and assign members
        PirateCrew strawHats = affiliationDb.createPirateCrew("Straw Hat Pirates", "Thousand Sunny", "Luffy");
        strawHats.addMember(luffy);
        strawHats.addMember(sanji);

        MarineCorps corps = affiliationDb.createMarineCorps("Marine HQ", "Smoker", 500000.0);
        corps.addMember(smoker);

        System.out.println("=========== MODULE 2: VALIDATION DEMO ===========");
        PirateCrew foxyPirates = affiliationDb.createPirateCrew("Foxy Pirates", "Sea Fox", "Foxy");
        boolean doubleAssign = foxyPirates.addMember(sanji);
        System.out.println("Attempted to add Sanji (already in Straw Hats) to Foxy Pirates -> success: " + doubleAssign);
        System.out.println();

        // Module 3: create and assign a Devil Fruit
        DevilFruit gomuGomu = fruitDb.createDevilFruit("Gomu Gomu no Mi", "Paramecia", "Grants a rubber body.");
        gomuGomu.assignToNewUser(luffy);

        System.out.println("=========== MODULE 3: VALIDATION DEMO ===========");
        boolean doubleFruitAssign = gomuGomu.assignToNewUser(sanji);
        System.out.println("Attempted to assign Gomu Gomu no Mi (already owned by Luffy) to Sanji -> success: " + doubleFruitAssign);
        System.out.println();

        System.out.println("=========== CHARACTER PROFILES ===========");
        characterDb.viewAllCharacters();

        System.out.println("=========== ROLE-SPECIFIC DUTIES ===========");
        for (Character c : characterDb.getAllCharacters()) {
            c.performDuty();
        }

        System.out.println();
        System.out.println("=========== GROUPS ===========");
        affiliationDb.viewAllGroups();

        System.out.println("=========== DEVIL FRUITS ===========");
        fruitDb.viewAllDevilFruits();

        // Simulate Luffy's death to demonstrate reincarnation
        luffy.setStatus("Dead");
        fruitDb.releaseFruitOnDeath(luffy);
        System.out.println("=========== AFTER REINCARNATION ===========");
        gomuGomu.displayProfile();
        System.out.println("Straw Hats total active bounty: " + strawHats.getTotalCrewBounty());
    }
}
