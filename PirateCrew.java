import java.util.ArrayList;

public class PirateCrew {
    private static int nextID = 1;
    private int crewID;
    private String crewName;
    private String shipName;
    private String captainName;
    private ArrayList<Pirate> members;

    public PirateCrew(String crewName, String shipName) {
        crewID = nextID;
        nextID++;
        this.crewName = crewName;
        this.shipName = shipName;
        captainName = "None";
        this.members = new ArrayList<>();
    }

    public int getCrewID() { return crewID; }

    public String getCrewName() { return crewName; }
    public void setCrewName(String crewName) {
        if (crewName != null && !crewName.isEmpty()) {
            this.crewName = crewName;
        }
    }

    public String getShipName() { return shipName; }
    public void setShipName(String shipName) {
        if (shipName != null && !shipName.isEmpty()) {
            this.shipName = shipName;
        }
    }

    public String getCaptainName() { return captainName; }
    public void setCaptainName(String captainName) {
        if (captainName != null && !captainName.isEmpty()) {
            this.captainName = captainName;
        }
    }

    public void addMember(Pirate p) {
        members.add(p);
    }

    public void removeMember(Pirate p) {
        members.remove(p);
    }

    public long getTotalCrewBounty() {
        long total = 0;
        for (Pirate p : members) {
            if (p.getStatus().equals("Free"))
            total += p.getBounty();
        }
        return total;
    }

    public void displayCrew() {
        System.out.println("Crew ID: " + crewID);
        System.out.println("Crew Name: " + crewName);
        System.out.println("Ship Name: " + shipName);
        System.out.println("Captain Name: " + captainName);
        System.out.println("Total Crew Bounty: " + getTotalCrewBounty());
        for (Pirate p : members) {
            p.displayProfile();
        }
    }
}
