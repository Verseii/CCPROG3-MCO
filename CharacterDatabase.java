package opums;

import java.util.ArrayList;
import java.util.List;

/**
 * Module 1: Character Database.
 * <p>
 * Centralized, in-memory registry of all {@link Character} entities
 * (Pirates, Marines, Pirate Hunters, Civilians) in the system. Provides
 * controlled add / view / modify(delete) operations. Note that "modify" of
 * type-specific fields is performed directly through each character's own
 * setters after retrieval via {@link #viewCharacter(int)}; this class is
 * responsible for the collection-level bookkeeping (uniqueness, lookup,
 * removal).
 */
public class CharacterDatabase {

    /** All characters currently registered in the system. */
    private final List<Character> characters;

    /** Constructs an empty character database. */
    public CharacterDatabase() {
        this.characters = new ArrayList<>();
    }

    /**
     * Adds a new character to the database. Characters must be created as
     * a specific concrete subtype (Pirate, Marine, PirateHunter, Civilian);
     * a plain/generic character cannot exist, which is enforced simply by
     * {@link Character} being abstract.
     *
     * @param character the character to add
     * @return true if added, false if the character is null or already present
     */
    public boolean addCharacter(Character character) {
        if (character == null || characters.contains(character)) {
            return false;
        }
        return characters.add(character);
    }

    /**
     * Retrieves a character by ID.
     *
     * @param characterId the ID to search for
     * @return the matching character, or null if not found
     */
    public Character viewCharacter(int characterId) {
        for (Character c : characters) {
            if (c.getCharacterId() == characterId) {
                return c;
            }
        }
        return null;
    }

    /**
     * Removes a character from the database by ID.
     *
     * @param characterId the ID of the character to delete
     * @return true if a matching character was found and removed
     */
    public boolean deleteCharacter(int characterId) {
        Character target = viewCharacter(characterId);
        if (target == null) {
            return false;
        }
        return characters.remove(target);
    }

    /**
     * Returns an unmodifiable view of every character currently registered.
     *
     * @return list of all characters
     */
    public List<Character> getAllCharacters() {
        return java.util.Collections.unmodifiableList(characters);
    }

    /**
     * Prints the profile of every registered character.
     */
    public void viewAllCharacters() {
        if (characters.isEmpty()) {
            System.out.println("No characters registered.");
            return;
        }
        for (Character c : characters) {
            c.displayProfile();
            System.out.println();
        }
    }
}
