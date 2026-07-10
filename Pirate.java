package opums;

/**
 * Represents a Pirate character. Pirates carry a bounty, hold a role within
 * their crew, may be the crew's captain, and belong to at most one
 * {@link PirateCrew} at a time.
 */
public class Pirate extends Character {

    /** Current bounty of this pirate, in Berries. Must never be negative. */
    private double bounty;

    /** The pirate's current role within the crew (e.g., "Captain", "Cook"). */
    private String pirateRole;

    /** Whether this pirate is the captain of their crew. */
    private boolean isCaptain;

    /** The crew this pirate currently belongs to; null if unaffiliated. */
    private PirateCrew pirateCrew;

    /**
     * Constructs a new Pirate.
     *
     * @param name       name of the pirate
     * @param alias      alias of the pirate
     * @param origin     origin of the pirate
     * @param status     initial status
     * @param bounty     starting bounty (negative values are treated as 0)
     * @param pirateRole role within the crew
     * @param isCaptain  whether this pirate is a captain
     */
    public Pirate(String name, String alias, String origin, String status,
                   double bounty, String pirateRole, boolean isCaptain) {
        super(name, alias, origin, status);
        setBounty(bounty);
        this.pirateRole = pirateRole;
        this.isCaptain = isCaptain;
        this.pirateCrew = null;
    }

    /** @return current bounty in Berries */
    public double getBounty() { return bounty; }

    /**
     * Assigns or modifies this pirate's bounty. A negative value is
     * rejected to preserve data integrity; the bounty is left unchanged in
     * that case.
     *
     * @param bounty the new bounty amount
     */
    public void setBounty(double bounty) {
        if (bounty >= 0) {
            this.bounty = bounty;
        }
    }

    /** @return this pirate's current role in the crew */
    public String getPirateRole() { return pirateRole; }

    /** @param pirateRole new role for this pirate */
    public void setPirateRole(String pirateRole) { this.pirateRole = pirateRole; }

    /** @return true if this pirate is the crew's captain */
    public boolean isCaptain() { return isCaptain; }

    /** @param captain new captain flag */
    public void setCaptain(boolean captain) { this.isCaptain = captain; }

    /** @return the crew this pirate belongs to, or null if none */
    public PirateCrew getPirateCrew() { return pirateCrew; }

    /**
     * Assigns (or reassigns) this pirate to a pirate crew. This only
     * updates the pirate's own reference; {@link PirateCrew#addMember}
     * is responsible for keeping the crew's member list in sync so that a
     * pirate is never listed under two crews at once.
     *
     * @param crew the crew to assign this pirate to (may be null to detach)
     */
    void assignToPirateCrew(PirateCrew crew) {
        this.pirateCrew = crew;
    }

    /**
     * Displays this pirate's full profile: baseline attributes plus bounty
     * and crew information.
     */
    @Override
    public void displayProfile() {
        System.out.println("--- Pirate Profile ---");
        displayBaseline();
        System.out.println("Bounty         : " + bounty + " Berries");
        System.out.println("Pirate Role    : " + pirateRole);
        System.out.println("Is Captain     : " + isCaptain);
        System.out.println("Pirate Crew    : " + (pirateCrew == null ? "None" : pirateCrew.getCrewName()));
    }

    /**
     * Performs a duty determined by this pirate's role within the crew.
     * The output message varies based on {@link #pirateRole}.
     */
    @Override
    public void performDuty() {
        if (pirateRole == null) {
            System.out.println(getName() + " is idling around the ship...");
            return;
        }
        switch (pirateRole) {
            case "Captain":
                System.out.println(getName() + " is commanding the crew and charting the next adventure...");
                break;
            case "Cook":
                System.out.println(getName() + " is cooking for the crew...");
                break;
            case "Navigator":
                System.out.println(getName() + " is plotting the ship's course...");
                break;
            case "Swordsman":
                System.out.println(getName() + " is training and guarding the ship...");
                break;
            case "Sniper":
                System.out.println(getName() + " is keeping watch and sharpshooting from the crow's nest...");
                break;
            case "Doctor":
                System.out.println(getName() + " is tending to the crew's injuries...");
                break;
            case "Shipwright":
                System.out.println(getName() + " is repairing the ship...");
                break;
            case "Archaeologist":
                System.out.println(getName() + " is researching ancient history...");
                break;
            case "Musician":
                System.out.println(getName() + " is entertaining the crew with music...");
                break;
            default:
                System.out.println(getName() + " is performing duties as " + pirateRole + "...");
        }
    }
}
