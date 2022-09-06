package minermania.player;

import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;

public class Upgrade {

    //Attributi:
    //STATIC FIELD
    public static final int[] FUELPOWERUPGRADE = {10, 15, 20, 25, 35, 50};
    public static int[] UPGRADECOST = {20, 30, 40, 50, 70, 100};
    public static int TEXTURECOST;
    public static int FUELCOST;

    private Player player;
    private Inventory inventory;

    //Metodi:
    public Upgrade(Player player, Inventory inventory) {
        this.player = player;
        this.inventory = inventory;
        inizializedCost();
    }

    //Metodo per inizializzare i costi, che variano in base alla modalità selezionata
    private void inizializedCost() {
        for (int i = 0; i < UPGRADECOST.length; i++) {
            UPGRADECOST[i] *= MULTIPLIER_ELEMENTS_UPGRADE;
        }
        FUELCOST = 5 * MULTIPLIER_ELEMENTS_UPGRADE;
        TEXTURECOST = 20 * MULTIPLIER_ELEMENTS_UPGRADE;
    }//end method inizializedCost()

    //Restituisce il quantitativo di potenza del nuovo upgrade
    public int getPowerUpgrade() {
        for (int i = 0; i < FUELPOWERUPGRADE.length - 1; i++) {
            if (player.getPower() == FUELPOWERUPGRADE[i]) {
                return FUELPOWERUPGRADE[i + 1];
            }
        }
        return -1; //Sei già al livello massimo
    }//end method getPowerUpgrade()

    //Restituisce il quantitativo di carburante del nuovo upgrade
    public int getFuelUpgrade() {
        for (int i = 0; i < FUELPOWERUPGRADE.length - 1; i++) {
            if (player.getFuelMax() == FUELPOWERUPGRADE[i] * 1000) {
                return FUELPOWERUPGRADE[i + 1] * 1000; //*1000 perchè ha una scala differente rispetto alla potenza
            }
        }
        return -1; //Sei già al livello massimo
    }//end method getFuelUpgrade()

    //Effettua l'upgrade del carburante, se si hanno abbastanza coins
    public boolean fuelUpgrade() {
        if (inventory.detractCoins(UPGRADECOST[getFuelID()])) {
            player.setFuelMax(getFuelUpgrade());
            player.setFuel(player.getFuelMax());
            return true;
        }
        return false;
    }//end method fuelUpgrade()

    //Effettua l'upgrade della potenza, se si hanno abbastanza coins
    public boolean powerUpgrade() {
        if (inventory.detractCoins(UPGRADECOST[getPowerID()])) {
            player.setPower(getPowerUpgrade());
            return true;
        }
        return false;
    }//end method powerUpgrade()

    //Restituisce l'indice (dell'array) del livello attuale 
    public int getFuelID() {
        for (int i = 0; i < FUELPOWERUPGRADE.length; i++) {
            if (getFuelUpgrade() == FUELPOWERUPGRADE[i] * 1000) {
                return i - 1;
            }
        }
        return 0;
    }//end method getFuelID()

    //Restituisce l'indice (dell'array) del livello attuale 
    public int getPowerID() {
        for (int i = 0; i < FUELPOWERUPGRADE.length; i++) {
            if (getPowerUpgrade() == FUELPOWERUPGRADE[i]) {
                return i - 1;
            }
        }
        return 0;
    }//end method getPowerID()

    //Controllo se la texture richiesta è sbloccata
    public boolean isTextureUnlocked(int id) {
        return player.isTextureUnlocked(id) == 1;
    }

    //Acquisto la texture se si hanno abbastanza coins
    public boolean buyTexture() {
        return inventory.detractCoins(TEXTURECOST);
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

}//end class
