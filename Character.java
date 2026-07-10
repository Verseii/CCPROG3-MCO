package opums;

import java.util.Arrays;
import java.util.List;

/**
 * OPUMS - One Piece Universe Management System
 * <p>
 * Abstract base class representing any individual tracked by the Character
 * Database (Module 1). Encapsulates the baseline attributes and behavior
 * shared by all character types: Pirates, Marines, Pirate Hunters, and
 * Civilians. Concrete subclasses must define how a profile is displayed and
 * how the character performs its role-specific duty.
 */
public abstract class Character {

    /** Counter used to auto-generate unique, sequential character IDs. */
    private static int idCounter = 1;

    /** List of statuses a character is allowed to hold. */
    private static final List<String> VALID_STATUSES = Arrays.asList("Free", "Captured", "Dead");

    /** Unique, system-generated identifier for this character. */
    private final int characterId;

    /** Full given/known name of the character (e.g., "Luffy"). */
    private String name;

    /** Epithet or alias of the character (e.g., "Straw Hat"). */
    private String alias;

    /** Home origin of the character (e.g., "East Blue"). */
    private String origin;

    /** Current life/capture status: "Free", "Captured", or "Dead". */
    private String status;

    /** Name of the Devil Fruit power the character currently wields, if any. */
    private String devilFruitPower;

    /** Current amount of money, in Berries, the character is carrying. */
    private double wallet;

    /**
     * Constructs a new Character with the given baseline attributes.
     * The character ID is auto-generated and the wallet defaults to 0.
     *
     * @param name   name of the character
     * @param alias  alias/epithet of the character
     * @param origin home origin of the character
     * @param status initial status; defaults to "Free" if invalid
     */
    public Character(String name, String alias, String origin, String status) {
        this.characterId = idCounter++;
        this.name = name;
        this.alias = alias;
        this.origin = origin;
        setStatus(status);
        this.devilFruitPower = "";
        this.wallet = 0.0;
    }

    /** @return the unique character ID */
    public int getCharacterId() { return characterId; }

    /** @return the character's name */
    public String getName() { return name; }

    /** @param name new name for the character */
    public void setName(String name) { this.name = name; }

    /** @return the character's alias */
    public String getAlias() { return alias; }

    /** @param alias new alias for the character */
    public void setAlias(String alias) { this.alias = alias; }

    /** @return the character's origin */
    public String getOrigin() { return origin; }

    /** @param origin new origin for the character */
    public void setOrigin(String origin) { this.origin = origin; }

    /** @return the character's current status */
    public String getStatus() { return status; }

    /**
     * Sets the character's status. Only "Free", "Captured", and "Dead" are
     * accepted; any other value is rejected and the status is left as
     * "Free" (on construction) or unchanged (on later calls).
     *
     * @param status the desired status
     */
    public void setStatus(String status) {
        if (status != null && VALID_STATUSES.contains(status)) {
            this.status = status;
        } else if (this.status == null) {
            this.status = "Free";
        }
    }

    /** @return the name of the Devil Fruit power currently held, or "" if none */
    public String getDevilFruitPower() { return devilFruitPower; }

    /**
     * Records the name of the Devil Fruit power this character currently
     * wields. Package-private by design: this attribute must only ever be
     * changed as a side effect of {@link DevilFruit#assignToNewUser} or
     * {@link DevilFruit#triggerReincarnation}, so that a character's
     * recorded power can never drift out of sync with the Devil Fruit
     * Database's own ownership records (Module 3's registry-exclusivity
     * requirement).
     *
     * @param devilFruitPower name of the Devil Fruit power to record
     */
    void setDevilFruitPower(String devilFruitPower) {
        this.devilFruitPower = (devilFruitPower == null) ? "" : devilFruitPower;
    }

    /** @return the current wallet balance, in Berries */
    public double getWallet() { return wallet; }

    /**
     * Directly sets the wallet balance. Rejected (no-op) if the given
     * amount is negative, protecting data integrity.
     *
     * @param wallet the new wallet balance
     */
    public void setWallet(double wallet) {
        if (wallet >= 0) {
            this.wallet = wallet;
        }
    }

    /**
     * Adds Berries to the character's wallet.
     *
     * @param amount amount to add; ignored if not positive
     */
    public void addToWallet(double amount) {
        if (amount > 0) {
            this.wallet += amount;
        }
    }

    /**
     * Deducts Berries from the character's wallet, only if sufficient funds
     * are available.
     *
     * @param amount amount to deduct
     * @return true if the deduction succeeded, false otherwise
     */
    public boolean deductFromWallet(double amount) {
        if (amount > 0 && hasEnoughMoney(amount)) {
            this.wallet -= amount;
            return true;
        }
        return false;
    }

    /**
     * Checks whether the character's wallet holds at least the given amount.
     *
     * @param amount amount to check against
     * @return true if wallet balance &gt;= amount
     */
    public boolean hasEnoughMoney(double amount) {
        return this.wallet >= amount;
    }

    /**
     * Displays this character's full profile. Each subclass overrides this
     * to reveal its own role-specific details in addition to the baseline
     * attributes.
     */
    public abstract void displayProfile();

    /**
     * Performs the duty relevant to this character's role. The behavior
     * varies per concrete subclass (and, in the case of Pirate, per role
     * within the crew).
     */
    public abstract void performDuty();

    /**
     * Prints the baseline attributes shared by every character. Intended to
     * be called by subclasses at the start of their displayProfile().
     */
    protected void displayBaseline() {
        System.out.println("Character ID   : " + characterId);
        System.out.println("Name           : " + name);
        System.out.println("Alias          : " + alias);
        System.out.println("Origin         : " + origin);
        System.out.println("Status         : " + status);
        System.out.println("Devil Fruit    : " + (devilFruitPower.isEmpty() ? "None" : devilFruitPower));
        System.out.println("Wallet         : " + wallet + " Berries");
    }

    /** @return a short, human-readable representation of this character */
    @Override
    public String toString() {
        return "[" + characterId + "] " + name + " (\"" + alias + "\")";
    }
}
