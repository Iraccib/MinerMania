package minermania.player;

public class Upgrade {
    
    //Attributi:

    //STATIC FIELD
    public static final int[] FUELPOWERUPGRADE = {10, 15, 20, 25, 35, 50};
    public static final int[] UPGRADECOST = {20, 30, 40, 50, 70, 100};
    public static final int TEXTURECOST = 20;

    private Player player;
    private Inventory inventory;
    
    //Metodi:

    public Upgrade(Player player, Inventory inventory) {
        this.player = player;
        this.inventory = inventory;
    }

    public int getPowerStatus() {
        for (int i = 0; i < FUELPOWERUPGRADE.length - 1; i++) {
            if (player.getPower() == FUELPOWERUPGRADE[i]) {
                return FUELPOWERUPGRADE[i + 1];
            }
        }
        return -1; //Sei già al livello massimo
    }

    public int getFuelUpgrade() {
        for (int i = 0; i < FUELPOWERUPGRADE.length - 1; i++) {
            if (player.getFuelMax() == FUELPOWERUPGRADE[i] * 1000) {
                return FUELPOWERUPGRADE[i + 1] * 1000;
            }
        }
        return -1; //Sei già al livello massimo
    }

    public boolean fuelUpgrade() {
        if (inventory.detractCoins(UPGRADECOST[getFuelID()])) {
            player.setFuelMax(getFuelUpgrade());
            player.setFuel(player.getFuelMax());
            return true;
        }
        return false;
    }

    public boolean powerUpgrade() {
        if (inventory.detractCoins(UPGRADECOST[getPowerID()])) {
            player.setPower(getPowerStatus());
            return true;
        }
        return false;
    }

    public int getFuelID() {
        for (int i = 0; i < FUELPOWERUPGRADE.length; i++) {
            if (getFuelUpgrade() == FUELPOWERUPGRADE[i] * 1000) {
                return i - 1;
            }
        }
        return 0;
    }

    public int getPowerID() {
        for (int i = 0; i < FUELPOWERUPGRADE.length; i++) {
            if (getPowerStatus() == FUELPOWERUPGRADE[i]) {
                return i - 1;
            }
        }
        return 0;
    }

    //Controllo se la texture richiesta è sbloccata
    public boolean isTextureUnlocked(int id) {
        return player.isTextureUnlocked(id) == 1;
    }

    public boolean buyTexture() {
        return inventory.detractCoins(TEXTURECOST);
    }

}//End class
