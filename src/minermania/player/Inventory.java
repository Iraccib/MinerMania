package minermania.player;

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
    public void addStone() {
        stones++;
    }

    public void addDiamonds() {
        diamonds++;
    }

    public void addMultipleCoins(int coins) {
        this.coins += coins;
    }
    //_____________________________________________

    //Azzeramento inventario
    public void reset() {
        stones = 0;
        coins = 0;
        diamonds = 0;
    }

    /*
    Metodo per sottrarre pietre dall'inventario. 
    Se le pietre da sottrarre sono superiori a quelle possedute il metodo ritorna 0, altrimenti 1.
     */
    public boolean detractStones(int stones) {
        if (stones <= this.stones) {
            this.stones = this.stones - stones;
            return true;
        } else {
            return false;
        }
    }

    /*
    Metodo per sottrarre monete dall'inventario. 
    Se le monete da sottrarre sono superiori a quelle possedute il metodo ritorna 0, altrimenti 1.
     */
    public boolean detractCoins(int coins) {
        if (coins <= this.coins) {
            this.coins = this.coins - coins;
            return true;
        } else {
            return false;
        }
    }

    /*
    Metodo per sottrarre diamanti dall'inventario. 
    Se i diamanti da sottrarre sono superiori a quelli posseduti il metodo ritorna 0, altrimenti 1.
     */
    public boolean detractDiamonds(int diamonds) {
        if (diamonds <= this.diamonds) {
            this.diamonds = this.diamonds - diamonds;
            return true;
        } else {
            return false;
        }
    }

    public int getStones() {
        return stones;
    }

    public int getCoins() {
        return coins;
    }

    public int getDiamonds() {
        return diamonds;
    }

}//Fine Classe
