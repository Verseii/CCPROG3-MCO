public class Pirate extends Character {
    private long bounty;
    private String pirateRole;
    private boolean isCaptain;
    private String pirateCrew;

    public Pirate(String name, String alias, String origin) {
        super(name, alias, origin);
        bounty = 0;
        isCaptain = false;
        pirateCrew = null;
        pirateRole = "CrewMember";
    }

    public long getBounty() { return bounty; }
    public void setBounty(int bounty) {
        if (bounty >= 0) {
            this.bounty = bounty;
        }
    }

    public String getPirateRole() { return pirateRole; }
    public void setPirateRole(String pirateRole) {
        if (pirateRole != null && !pirateRole.isEmpty()) {
            this.pirateRole = pirateRole;
        }
    }

    public boolean getIsCaptain() { return isCaptain; }
    public void setIsCaptain(boolean isCaptain) {
        this.isCaptain = isCaptain;
    }

    public String getPirateCrew() { return pirateCrew; }
    public void setPirateCrew(String pirateCrew) {
        if (pirateCrew != null && !pirateCrew.isEmpty()) {
            this.pirateCrew = pirateCrew;
        }
    }

    @Override
    public void performDuty() {
        switch (pirateRole) {
            case "Captain":
                System.out.println("Leading the crew. . .");
                break;
            case "Cook":
                System.out.println("Cooking for the crew. . .");
                break;
            case "Navigator":
                System.out.println("Navigating the seas. . .");
                break;
            default:
                System.out.println("Performing crew duties. . .");
                break;
        }
    }
    @Override 
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Bounty: " + bounty);
        System.out.println("Role: " + pirateRole);
        System.out.println("Captain: " + isCaptain);
        System.out.println("Crew: " + pirateCrew);
    }
}
