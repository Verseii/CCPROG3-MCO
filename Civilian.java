package opums;

/**
 * Represents a Civilian character: an ordinary resident of the One Piece
 * world who is neither a pirate, marine, nor pirate hunter.
 */
public class Civilian extends Character {

    /** The civilian's profession or occupation. */
    private String profession;

    /** The civilian's home residence/town. */
    private String residence;

    /**
     * Constructs a new Civilian.
     *
     * @param name       name of the civilian
     * @param alias      alias of the civilian
     * @param origin     origin of the civilian
     * @param status     initial status
     * @param profession profession/occupation
     * @param residence  home residence
     */
    public Civilian(String name, String alias, String origin, String status,
                     String profession, String residence) {
        super(name, alias, origin, status);
        this.profession = profession;
        this.residence = residence;
    }

    /** @return this civilian's profession */
    public String getProfession() { return profession; }

    /** @param profession new profession */
    public void setProfession(String profession) { this.profession = profession; }

    /** @return this civilian's residence */
    public String getResidence() { return residence; }

    /** @param residence new residence */
    public void setResidence(String residence) { this.residence = residence; }

    /**
     * Displays this civilian's full profile: baseline attributes plus
     * profession and residence.
     */
    @Override
    public void displayProfile() {
        System.out.println("--- Civilian Profile ---");
        displayBaseline();
        System.out.println("Profession     : " + profession);
        System.out.println("Residence      : " + residence);
    }

    /**
     * Performs this civilian's duty: going about their profession's
     * day-to-day work.
     */
    @Override
    public void performDuty() {
        System.out.println(getName() + " is working as a " + profession + "...");
    }
}
