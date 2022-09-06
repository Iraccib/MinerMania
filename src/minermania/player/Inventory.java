package minermania.player;

import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;

public class Inventory {

    //Attributi:
    private int stones;
    private int coins;
    private int diamonds;

    //Metodi:
    //Costruttore 1 per inizializzare un inventario vuoto
    public Inventory() {
        stones = 0;
        coins = 0;
        diamonds = 0;
    }

    //Costruttore 2 per ripristinare lo stato di un inventario
    public Inventory(int stones, int coins, int diamonds) {
        this.stones = stones;
        this.coins = coins;
        this.diamonds = diamonds;
    }

    //_____________________________________________
    //Metodi per incrementare i singoli valori:
    public void addStones() {
        this.stones += MULTIPLIER_ELEMENTS_UPGRADE;
    }

    public void addDiamonds() {
        this.diamonds += MULTIPLIER_ELEMENTS_UPGRADE;
    }

    public void addMultipleCoins(int coins) {
        this.coins += coins*MULTIPLIER_ELEMENTS_UPGRADE;
    }
    //_____________________________________________

    //Azzeramento inventario, richiamato in caso di morte/esaurimento carburante
    public void reset() {
        stones = 0;
        coins = 0;
        diamonds = 0;
    }

    //Metodo per sottrarre pietre dall'inventario. 
    //Se le pietre da sottrarre sono superiori a quelle possedute il metodo ritorna false, altrimenti true.
    public boolean detractStones(int stones) {
        if (stones <= this.stones) {
            this.stones = this.stones - stones;
            return true;
        } else {
            return false;
        }
    }//end method detractStones()

    public boolean detractCoins(int coins) {
        if (coins <= this.coins) {
            this.coins = this.coins - coins;
            return true;
        } else {
            return false;
        }
    }//end method detractCoins()

    public boolean detractDiamonds(int diamonds) {
        if (diamonds <= this.diamonds) {
            this.diamonds = this.diamonds - diamonds;
            return true;
        } else {
            return false;
        }
    }//end method detractDiamonds()

    public int getStones() {
        return stones;
    }

    public int getCoins() {
        return coins;
    }

    public int getDiamonds() {
        return diamonds;
    }

}//end class
