package game.ascii.kjam25;

public class Secrets {
    private String salpeterName, dynamiteName;
    private boolean unlockedSalpeter, unlockedDynamite;
    private boolean bikeUnlocked;
    public Secrets() {}
    public String getSalpeterName() {
        return salpeterName;
    }
    public String getDynamiteName() {
        return dynamiteName;
    }
    public boolean isSalpeterUnlocked() {
        return unlockedSalpeter;
    }
    public boolean isDynamiteUnlocked() {
        return unlockedDynamite;
    }
    public boolean isBikeUnlocked() {
        return bikeUnlocked;
    }
    public void unlockSalpeter() {
        salpeterName = "Salpeter";
        unlockedSalpeter = true;
    }
    public void unlockDynamite() {
        dynamiteName = "Dynamit";
        unlockedDynamite = true;
    }
    public void unlockBike() {
        bikeUnlocked = true;
    }
}
