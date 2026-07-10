package opums;

/**
 * Represents a Marine character, an agent of the World Government's naval
 * forces. Marines hold a rank and belong to at most one {@link MarineCorps}
 * unit at a time.
 */
public class Marine extends Character {

    /** Current rank of the marine (e.g., "Ensign", "Vice Admiral"). */
    private String rank;

    /** The Marine Corps unit this marine is currently assigned to. */
    private MarineCorps marineCorps;

    /**
     * Constructs a new Marine.
     *
     * @param name   name of the marine
     * @param alias  alias of the marine
     * @param origin origin of the marine
     * @param status initial status
     * @param rank   starting rank
     */
    public Marine(String name, String alias, String origin, String status, String rank) {
        super(name, alias, origin, status);
        this.rank = rank;
        this.marineCorps = null;
    }

    /** @return this marine's current rank */
    public String getRank() { return rank; }

    /** @param rank new rank (direct setter; prefer {@link #promoteRank}) */
    public void setRank(String rank) { this.rank = rank; }

    /** @return the Marine Corps unit this marine belongs to, or null if unassigned */
    public MarineCorps getMarineCorps() { return marineCorps; }

    /**
     * Assigns (or reassigns) this marine to a Marine Corps unit. This only
     * updates the marine's own reference; {@link MarineCorps#addMember} is
     * responsible for keeping the unit's member list in sync.
     *
     * @param corps the Marine Corps unit to assign this marine to (may be null to detach)
     */
    void assignToMarineCorps(MarineCorps corps) {
        this.marineCorps = corps;
    }

    /**
     * Changes this marine's rank, e.g. following a promotion.
     *
     * @param newRank the new rank to assign
     */
    public void promoteRank(String newRank) {
        if (newRank != null && !newRank.isBlank()) {
            this.rank = newRank;
        }
    }

    /**
     * Displays this marine's full profile: baseline attributes plus rank
     * and corps information.
     */
    @Override
    public void displayProfile() {
        System.out.println("--- Marine Profile ---");
        displayBaseline();
        System.out.println("Rank           : " + rank);
        System.out.println("Marine Corps   : " + (marineCorps == null ? "None" : marineCorps.getBaseLocation()));
    }

    /**
     * Performs this marine's duty: patrolling the seas to maintain justice.
     */
    @Override
    public void performDuty() {
        System.out.println(getName() + " is patrolling the seas...");
    }
}
