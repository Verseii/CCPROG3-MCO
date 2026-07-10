package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Marine Corps unit, an organized group of {@link Marine}
 * characters stationed at a base and led by a commander.
 */
public class MarineCorps {

    /** Counter used to auto-generate unique corps IDs. */
    private static int idCounter = 1;

    /** Unique identifier for this Marine Corps unit. */
    private final int corpsId;

    /** Designated headquarters location of this unit. */
    private String baseLocation;

    /** Name of the unit's designated commander. */
    private String corpsCommander;

    /** Financial resources available to this unit. Must never be negative. */
    private double operationalFunds;

    /** Members belonging to this unit. */
    private final List<Marine> members;

    /**
     * Constructs a new MarineCorps unit with no members.
     *
     * @param baseLocation     headquarters location
     * @param corpsCommander   name of the unit's commander
     * @param operationalFunds starting funds (negative values are treated as 0)
     */
    public MarineCorps(String baseLocation, String corpsCommander, double operationalFunds) {
        this.corpsId = idCounter++;
        this.baseLocation = baseLocation;
        this.corpsCommander = corpsCommander;
        setOperationalFunds(operationalFunds);
        this.members = new ArrayList<>();
    }

    /** @return unique corps ID */
    public int getCorpsId() { return corpsId; }

    /** @return headquarters location */
    public String getBaseLocation() { return baseLocation; }

    /** @param baseLocation new headquarters location */
    public void setBaseLocation(String baseLocation) { this.baseLocation = baseLocation; }

    /** @return name of the unit's commander */
    public String getCorpsCommander() { return corpsCommander; }

    /** @param corpsCommander new commander name */
    public void setCorpsCommander(String corpsCommander) { this.corpsCommander = corpsCommander; }

    /** @return current operational funds */
    public double getOperationalFunds() { return operationalFunds; }

    /**
     * Sets the unit's operational funds. Negative values are rejected to
     * preserve data integrity.
     *
     * @param operationalFunds the new funds amount
     */
    public void setOperationalFunds(double operationalFunds) {
        if (operationalFunds >= 0) {
            this.operationalFunds = operationalFunds;
        }
    }

    /** @return an unmodifiable view of the unit's members */
    public List<Marine> getMembers() {
        return java.util.Collections.unmodifiableList(members);
    }

    /**
     * Adds a marine to this unit, provided they are not already assigned to
     * a Marine Corps. Keeps the marine's own corps reference in sync.
     *
     * @param marine the marine to add
     * @return true if the marine was added, false if already assigned or null
     */
    public boolean addMember(Marine marine) {
        if (marine == null || marine.getMarineCorps() != null) {
            return false;
        }
        members.add(marine);
        marine.assignToMarineCorps(this);
        return true;
    }

    /**
     * Removes a marine from this unit, if currently a member. Clears the
     * marine's own corps reference.
     *
     * @param marine the marine to remove
     * @return true if the marine was removed, false if they were not a member
     */
    public boolean removeMember(Marine marine) {
        if (marine == null || !members.contains(marine)) {
            return false;
        }
        members.remove(marine);
        marine.assignToMarineCorps(null);
        return true;
    }

    /**
     * Prints a summary of the unit and lists each member's short profile.
     */
    public void viewGroup() {
        System.out.println("--- Marine Corps ---");
        System.out.println("Corps ID       : " + corpsId);
        System.out.println("Base Location  : " + baseLocation);
        System.out.println("Commander      : " + corpsCommander);
        System.out.println("Operational Funds : " + operationalFunds + " Berries");
        System.out.println("Members:");
        for (Marine m : members) {
            System.out.println("  " + m);
        }
    }
}
