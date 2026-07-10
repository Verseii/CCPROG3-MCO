package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Pirate Crew, an organized group of {@link Pirate} characters
 * led by a captain. Tracks the crew's collective bounty, which excludes any
 * member who is currently Captured or Dead.
 */
public class PirateCrew {

    /** Counter used to auto-generate unique crew IDs. */
    private static int idCounter = 1;

    /** Unique identifier for this crew. */
    private final int crewId;

    /** The crew's popular name (e.g., "Straw Hats"). */
    private String crewName;

    /** Name of the crew's flagship. */
    private String shipName;

    /** Name of the crew's captain. */
    private String captainName;

    /** Members belonging to this crew. */
    private final List<Pirate> crewMembers;

    /**
     * Constructs a new PirateCrew with no members.
     *
     * @param crewName    the crew's popular name
     * @param shipName    the crew's flagship name
     * @param captainName the crew's captain's name
     */
    public PirateCrew(String crewName, String shipName, String captainName) {
        this.crewId = idCounter++;
        this.crewName = crewName;
        this.shipName = shipName;
        this.captainName = captainName;
        this.crewMembers = new ArrayList<>();
    }

    /** @return unique crew ID */
    public int getCrewId() { return crewId; }

    /** @return the crew's popular name */
    public String getCrewName() { return crewName; }

    /** @param crewName new crew name */
    public void setCrewName(String crewName) { this.crewName = crewName; }

    /** @return the crew's flagship name */
    public String getShipName() { return shipName; }

    /** @param shipName new ship name */
    public void setShipName(String shipName) { this.shipName = shipName; }

    /** @return the crew's captain's name */
    public String getCaptainName() { return captainName; }

    /** @param captainName new captain name */
    public void setCaptainName(String captainName) { this.captainName = captainName; }

    /** @return an unmodifiable view of the crew's members */
    public List<Pirate> getCrewMembers() {
        return java.util.Collections.unmodifiableList(crewMembers);
    }

    /**
     * Adds a pirate to this crew, provided they are not already affiliated
     * with a crew. Keeps the pirate's own crew reference in sync.
     *
     * @param pirate the pirate to add
     * @return true if the pirate was added, false if already in a crew or null
     */
    public boolean addMember(Pirate pirate) {
        if (pirate == null || pirate.getPirateCrew() != null) {
            return false;
        }
        crewMembers.add(pirate);
        pirate.assignToPirateCrew(this);
        return true;
    }

    /**
     * Removes a pirate from this crew, if they are currently a member.
     * Clears the pirate's own crew reference.
     *
     * @param pirate the pirate to remove
     * @return true if the pirate was removed, false if they were not a member
     */
    public boolean removeMember(Pirate pirate) {
        if (pirate == null || !crewMembers.contains(pirate)) {
            return false;
        }
        crewMembers.remove(pirate);
        pirate.assignToPirateCrew(null);
        return true;
    }

    /**
     * Computes the crew's total active bounty: the sum of bounties of all
     * members whose status is "Free". Captured or Dead members do not
     * contribute to this total.
     *
     * @return the total active crew bounty, in Berries
     */
    public double getTotalCrewBounty() {
        double total = 0;
        for (Pirate p : crewMembers) {
            if ("Free".equals(p.getStatus())) {
                total += p.getBounty();
            }
        }
        return total;
    }

    /**
     * Prints a summary of the crew and lists each member's short profile.
     */
    public void viewGroup() {
        System.out.println("--- Pirate Crew ---");
        System.out.println("Crew ID        : " + crewId);
        System.out.println("Crew Name      : " + crewName);
        System.out.println("Ship's Name    : " + shipName);
        System.out.println("Captain        : " + captainName);
        System.out.println("Total Bounty   : " + getTotalCrewBounty() + " Berries");
        System.out.println("Members:");
        for (Pirate p : crewMembers) {
            System.out.println("  " + p);
        }
    }
}
