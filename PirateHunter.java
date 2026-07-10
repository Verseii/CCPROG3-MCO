package opums;

/**
 * Represents a Pirate Hunter: an independent bounty hunter who tracks and
 * captures wanted pirates for reward money, unaffiliated with the World
 * Government's official Marine forces.
 */
public class PirateHunter extends Character {

    /** Primary combat style used by this pirate hunter. */
    private String combatStyle;

    /** Total number of pirates this hunter has turned over to the World Government. */
    private int confirmedCaptures;

    /**
     * Constructs a new PirateHunter.
     *
     * @param name        name of the pirate hunter
     * @param alias       alias of the pirate hunter
     * @param origin      origin of the pirate hunter
     * @param status      initial status
     * @param combatStyle primary combat style
     */
    public PirateHunter(String name, String alias, String origin, String status, String combatStyle) {
        super(name, alias, origin, status);
        this.combatStyle = combatStyle;
        this.confirmedCaptures = 0;
    }

    /** @return primary combat style */
    public String getCombatStyle() { return combatStyle; }

    /** @param combatStyle new combat style */
    public void setCombatStyle(String combatStyle) { this.combatStyle = combatStyle; }

    /** @return total confirmed captures */
    public int getConfirmedCaptures() { return confirmedCaptures; }

    /**
     * Directly sets the confirmed capture count. Negative values are
     * rejected to preserve data integrity.
     *
     * @param confirmedCaptures the new capture count
     */
    public void setConfirmedCaptures(int confirmedCaptures) {
        if (confirmedCaptures >= 0) {
            this.confirmedCaptures = confirmedCaptures;
        }
    }

    /**
     * Increments this hunter's confirmed capture count by one.
     */
    public void incrementConfirmedCaptures() {
        this.confirmedCaptures++;
    }

    /**
     * Displays this pirate hunter's full profile: baseline attributes plus
     * combat style and confirmed captures.
     */
    @Override
    public void displayProfile() {
        System.out.println("--- Pirate Hunter Profile ---");
        displayBaseline();
        System.out.println("Combat Style   : " + combatStyle);
        System.out.println("Confirmed Captures : " + confirmedCaptures);
    }

    /**
     * Performs this pirate hunter's duty: tracking down wanted pirates.
     */
    @Override
    public void performDuty() {
        System.out.println(getName() + " is hunting down wanted pirates...");
    }
}
