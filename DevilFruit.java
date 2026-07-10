package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Devil Fruit, a mythical fruit that grants supernatural
 * powers to the single character who consumes it. A fruit may be held by
 * only one character (the current owner) at any given time; when that
 * owner dies, the fruit's power is released back into the world and its
 * ownership history is preserved.
 */
public class DevilFruit {

    /** Counter used to auto-generate unique fruit IDs. */
    private static int idCounter = 1;

    /** Unique identifier for this fruit. */
    private final int fruitId;

    /** The specific name of the fruit (e.g., "Gomu Gomu no Mi"). */
    private String fruitName;

    /** Classification type of the fruit: "Paramecia", "Zoan", or "Logia". */
    private String category;

    /** Description of the traits/powers this fruit grants to its user. */
    private String primaryAbility;

    /** The character currently in possession of this fruit's power; null if unclaimed. */
    private Character currentOwner;

    /** Sequential record of all past owners of this fruit's power. */
    private final List<Character> historicalOwners;

    /**
     * Constructs a new, currently-unclaimed Devil Fruit.
     *
     * @param fruitName      the fruit's specific name
     * @param category       classification ("Paramecia", "Zoan", "Logia")
     * @param primaryAbility description of the granted powers
     */
    public DevilFruit(String fruitName, String category, String primaryAbility) {
        this.fruitId = idCounter++;
        this.fruitName = fruitName;
        this.category = category;
        this.primaryAbility = primaryAbility;
        this.currentOwner = null;
        this.historicalOwners = new ArrayList<>();
    }

    /** @return unique fruit ID */
    public int getFruitId() { return fruitId; }

    /** @return the fruit's specific name */
    public String getFruitName() { return fruitName; }

    /** @param fruitName new fruit name */
    public void setFruitName(String fruitName) { this.fruitName = fruitName; }

    /** @return the fruit's classification category */
    public String getCategory() { return category; }

    /** @param category new category */
    public void setCategory(String category) { this.category = category; }

    /** @return description of this fruit's granted powers */
    public String getPrimaryAbility() { return primaryAbility; }

    /** @param primaryAbility new ability description */
    public void setPrimaryAbility(String primaryAbility) { this.primaryAbility = primaryAbility; }

    /** @return the character currently holding this fruit's power, or null if unclaimed */
    public Character getCurrentOwner() { return currentOwner; }

    /** @return an unmodifiable view of this fruit's historical owners, in order */
    public List<Character> getHistoricalOwners() {
        return java.util.Collections.unmodifiableList(historicalOwners);
    }

    /**
     * Assigns this fruit's power to a new user, provided the fruit
     * currently has no owner. Also updates the character's
     * {@code devilFruitPower} attribute to reflect the new power.
     *
     * @param character the character who will consume/wield the fruit
     * @return true if the assignment succeeded, false if the fruit is
     *         already owned or the character is null
     */
    public boolean assignToNewUser(Character character) {
        if (character == null || currentOwner != null) {
            return false;
        }
        currentOwner = character;
        character.setDevilFruitPower(fruitName);
        return true;
    }

    /**
     * Triggers the reincarnation process: called when the current owner
     * dies. Moves the current owner into the historical owners list,
     * clears the current owner's devilFruitPower attribute, and marks the
     * fruit as available (ownerless) for world redistribution.
     *
     * @return true if reincarnation was triggered, false if there was no
     *         current owner to release
     */
    public boolean triggerReincarnation() {
        if (currentOwner == null) {
            return false;
        }
        historicalOwners.add(currentOwner);
        currentOwner.setDevilFruitPower("");
        currentOwner = null;
        return true;
    }

    /**
     * Displays this fruit's full profile, including its current and
     * historical owners.
     */
    public void displayProfile() {
        System.out.println("--- Devil Fruit Profile ---");
        System.out.println("Fruit ID       : " + fruitId);
        System.out.println("Fruit Name     : " + fruitName);
        System.out.println("Category       : " + category);
        System.out.println("Primary Ability: " + primaryAbility);
        System.out.println("Current Owner  : " + (currentOwner == null ? "Unclaimed" : currentOwner.getName()));
        System.out.print("Historical Owners: ");
        if (historicalOwners.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Character c : historicalOwners) {
                sb.append(c.getName()).append(", ");
            }
            sb.setLength(sb.length() - 2);
            System.out.println(sb);
        }
    }
}
