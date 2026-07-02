public class PirateHunter extends Character {
    private String combatStyle;
    private int confirmedCaptures;

    public PirateHunter(String name, String alias, String origin) {
        super(name, alias, origin);
        combatStyle = "Unknown";
        confirmedCaptures = 0;
    }

    public String getCombatStyle() { return combatStyle; }
    public void setCombatStyle(String combatStyle) {
        if (combatStyle != null && !combatStyle.isEmpty()) {
            this.combatStyle = combatStyle;
        }
    }

    public int getConfirmedCaptures() { return confirmedCaptures; }
    public void setConfirmedCaptures(int confirmedCaptures) {
        if (confirmedCaptures >= 0) {
            this.confirmedCaptures = confirmedCaptures;
        }
    }

     @Override
    public void performDuty() {
        System.out.println("Hunting pirates. . .");
    }

    @Override 
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Combat Style: " + combatStyle);
        System.out.println("Confirmed Captures: " + confirmedCaptures);
    }
}
