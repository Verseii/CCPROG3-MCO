public abstract class Character {
    private static int nextID = 1;
    private int characterID;
    private String name;
    private String alias;
    private String origin;
    private String status;
    private String devilFruitPower;
    private int wallet;

    public Character(String name, String alias, String origin) {
        characterID = nextID;
        nextID++;
        this.name = name;
        this.alias = alias;
        this.origin = origin;
        this.status = "Free";
        this.devilFruitPower = "";
        this.wallet = 0;
    }

    public int getCharacterID() { return characterID; }

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.isEmpty()){
            this.name = name;
        }
    }

    public String getAlias() { return alias; }
    public void setAlias(String alias) {
        if (alias != null && !alias.isEmpty()){
            this.alias = alias;
        }
    }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) {
        if (origin != null && !origin.isEmpty()){
            this.origin = origin;
        }
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        if (status != null && !status.isEmpty()){
            this.status = status;
        }
    }

    public String getDevilFruitPower() { return devilFruitPower; }
    public void setDevilFruitPower(String devilFruitPower) {
        if (devilFruitPower != null && !devilFruitPower.isEmpty())
            this.devilFruitPower = devilFruitPower;
    }

    public int getWallet() { return wallet; }
    public void setWallet(int wallet) {
        if (wallet >= 0)
            this.wallet = wallet;
    }

    public abstract void performDuty();

    public boolean hasEnoughMoney(int amount) {
        return wallet >= amount;
    }

    public void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("Alias: " + alias);
        System.out.println("Origin: " + origin);
        System.out.println("Status: " + status);
        System.out.println("Devil Fruit: " + devilFruitPower);
        System.out.println("Money: " + wallet);
    }
}