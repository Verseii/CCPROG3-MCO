package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Module 3: Devil Fruit Database.
 * <p>
 * Inventory-tracking registry for all {@link DevilFruit} entities in the
 * system, including their current and historical ownership. Enforces that
 * a fruit can only be assigned to a character while it has no current
 * owner (see {@link DevilFruit#assignToNewUser(Character)}).
 */
public class DevilFruitDatabase {

    /** All Devil Fruits currently registered. */
    private final List<DevilFruit> devilFruits;

    /** Constructs an empty Devil Fruit database. */
    public DevilFruitDatabase() {
        this.devilFruits = new ArrayList<>();
    }

    /**
     * Creates and registers a new, unclaimed Devil Fruit.
     *
     * @param fruitName      the fruit's specific name
     * @param category       classification ("Paramecia", "Zoan", "Logia")
     * @param primaryAbility description of the granted powers
     * @return the newly created fruit
     */
    public DevilFruit createDevilFruit(String fruitName, String category, String primaryAbility) {
        DevilFruit fruit = new DevilFruit(fruitName, category, primaryAbility);
        devilFruits.add(fruit);
        return fruit;
    }

    /**
     * Retrieves a Devil Fruit by ID.
     *
     * @param fruitId the ID to search for
     * @return the matching fruit, or null if not found
     */
    public DevilFruit viewDevilFruit(int fruitId) {
        for (DevilFruit f : devilFruits) {
            if (f.getFruitId() == fruitId) {
                return f;
            }
        }
        return null;
    }

    /** @return an unmodifiable view of all registered Devil Fruits */
    public List<DevilFruit> getAllDevilFruits() {
        return java.util.Collections.unmodifiableList(devilFruits);
    }

    /**
     * Finds the Devil Fruit (if any) currently held by the given character
     * and triggers its reincarnation. This is the single entry point for
     * handling a character's death from the Devil Fruit Database's
     * perspective: it performs the fruit's full release process (add to
     * historical owners, clear current owner, clear the character's
     * recorded power) in one call, satisfying the "automated system
     * trigger" the fruit-release process is described as in the spec,
     * while keeping the release logic entirely inside this registry
     * module.
     *
     * @param character the character who has died
     * @return true if a fruit was found and released, false if the
     *         character held no Devil Fruit
     */
    public boolean releaseFruitOnDeath(Character character) {
        if (character == null) {
            return false;
        }
        for (DevilFruit f : devilFruits) {
            if (f.getCurrentOwner() == character) {
                return f.triggerReincarnation();
            }
        }
        return false;
    }

    /**
     * Prints the profile of every registered Devil Fruit, including its
     * current and historical owners.
     */
    public void viewAllDevilFruits() {
        if (devilFruits.isEmpty()) {
            System.out.println("No Devil Fruits registered.");
            return;
        }
        for (DevilFruit f : devilFruits) {
            f.displayProfile();
            System.out.println();
        }
    }
}
