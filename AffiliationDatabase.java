package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Module 2: Affiliation Database.
 * <p>
 * Manages the collective organization of characters into {@link PirateCrew}
 * and {@link MarineCorps} groups. Group-level attribute editing is done
 * directly on the returned group objects via their own setters; this class
 * is responsible for creation and lookup of groups (Module 2's specified
 * functionalities: create, view, edit attributes, add members, remove
 * members - group deletion is not part of the specification).
 */
public class AffiliationDatabase {

    /** All pirate crews currently registered. */
    private final List<PirateCrew> pirateCrews;

    /** All Marine Corps units currently registered. */
    private final List<MarineCorps> marineCorpsUnits;

    /** Constructs an empty affiliation database. */
    public AffiliationDatabase() {
        this.pirateCrews = new ArrayList<>();
        this.marineCorpsUnits = new ArrayList<>();
    }

    /**
     * Creates and registers a new Pirate Crew.
     *
     * @param crewName    the crew's popular name
     * @param shipName    the crew's flagship name
     * @param captainName the crew's captain's name
     * @return the newly created crew
     */
    public PirateCrew createPirateCrew(String crewName, String shipName, String captainName) {
        PirateCrew crew = new PirateCrew(crewName, shipName, captainName);
        pirateCrews.add(crew);
        return crew;
    }

    /**
     * Creates and registers a new Marine Corps unit.
     *
     * @param baseLocation     headquarters location
     * @param corpsCommander   commander's name
     * @param operationalFunds starting funds
     * @return the newly created unit
     */
    public MarineCorps createMarineCorps(String baseLocation, String corpsCommander, double operationalFunds) {
        MarineCorps corps = new MarineCorps(baseLocation, corpsCommander, operationalFunds);
        marineCorpsUnits.add(corps);
        return corps;
    }

    /**
     * Retrieves a Pirate Crew by ID.
     *
     * @param crewId the ID to search for
     * @return the matching crew, or null if not found
     */
    public PirateCrew viewPirateCrew(int crewId) {
        for (PirateCrew crew : pirateCrews) {
            if (crew.getCrewId() == crewId) {
                return crew;
            }
        }
        return null;
    }

    /**
     * Retrieves a Marine Corps unit by ID.
     *
     * @param corpsId the ID to search for
     * @return the matching unit, or null if not found
     */
    public MarineCorps viewMarineCorps(int corpsId) {
        for (MarineCorps corps : marineCorpsUnits) {
            if (corps.getCorpsId() == corpsId) {
                return corps;
            }
        }
        return null;
    }

    /** @return an unmodifiable view of all registered pirate crews */
    public List<PirateCrew> getAllPirateCrews() {
        return java.util.Collections.unmodifiableList(pirateCrews);
    }

    /** @return an unmodifiable view of all registered Marine Corps units */
    public List<MarineCorps> getAllMarineCorpsUnits() {
        return java.util.Collections.unmodifiableList(marineCorpsUnits);
    }

    /**
     * Prints a summary of every registered group (pirate crews and Marine
     * Corps units), including their members.
     */
    public void viewAllGroups() {
        System.out.println("=== Pirate Crews ===");
        if (pirateCrews.isEmpty()) {
            System.out.println("None registered.");
        } else {
            for (PirateCrew crew : pirateCrews) {
                crew.viewGroup();
                System.out.println();
            }
        }
        System.out.println("=== Marine Corps Units ===");
        if (marineCorpsUnits.isEmpty()) {
            System.out.println("None registered.");
        } else {
            for (MarineCorps corps : marineCorpsUnits) {
                corps.viewGroup();
                System.out.println();
            }
        }
    }
}
