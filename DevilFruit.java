import java.util.ArrayList;

public class DevilFruit {

    private static int nextID = 1;
    private int fruitID;
    private String fruitName;
    private String category;
    private String primaryAbility;
    private Pirate currentOwner;
    private ArrayList<Pirate> historicalOwners;

    public DevilFruit(String fruitName, String category, String primaryAbility) {
        fruitID = nextID;
        nextID++;
        this.fruitName = fruitName;
        this.category = category;
        this.primaryAbility = primaryAbility;
        currentOwner = null;
        this.historicalOwners = new ArrayList<>();
    }

    public int getFruitID() { return fruitID; }

    public String getFruitName() { return fruitName; }
    public void setFruitName(String fruitName) {
        if(fruitName != null && !fruitName.isEmpty()) {
            this.fruitName = fruitName;
        }
    }

    public String getCategory() { return category; }
    public void setCategory(String category) {
        if(category != null && !category.isEmpty()) {
            this.category = category;
        }
    }

    public String getPrimaryAbility() { return primaryAbility; }
    public void setPrimaryAbility(String primaryAbility) {
        if(primaryAbility != null && !primaryAbility.isEmpty()) {
            this.primaryAbility = primaryAbility;
        }
    }

    public Pirate getCurrentOwner() { return currentOwner; }

    public ArrayList<Pirate> getHistoricalOwners() { return historicalOwners; }

    public void assignToNewUser (Pirate p) {
        if(currentOwner == null) {
            currentOwner = p;
        }
    }

    public void triggerReincarnation() {
        historicalOwners.add(currentOwner);
        currentOwner = null;
    }

    public void displayFruit() {
        System.out.println("Fruit Name: " + fruitName);
        System.out.println("Category: " + category);
        System.out.println("Primary Ability: " + primaryAbility);
        if (currentOwner != null) {
            System.out.println("Current Owner: " + currentOwner.getName());
        } else {
            System.out.println("Current Owner: None");
        }
        System.out.println("Historical Owners:");
        if (historicalOwners.isEmpty()) {
            System.out.println("None");
        } else {
        for (Pirate p : historicalOwners) {
            System.out.println("- " + p.getName());
            }
        }
    }
}
