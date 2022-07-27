package minermania.giocatore;

public class Upgrade {

    //STATIC FIELD
    public static final int[] UPGRADEPOTENZACARBURANTE = {10, 15, 20, 25, 35, 50};
    public static final int[] COSTOUPGRADE = {20, 30, 40, 50, 70, 100};
    public static final int COSTOTEXTURE = 20;

    private Giocatore giocatore;
    private Inventario inventario;

    public Upgrade(Giocatore giocatore, Inventario inventario) {
        this.giocatore = giocatore;
        this.inventario = inventario;
    }

    public int getUpgradePotenza() {
        for (int i = 0; i < UPGRADEPOTENZACARBURANTE.length - 1; i++) {
            if (giocatore.getPotenza() == UPGRADEPOTENZACARBURANTE[i]) {
                return UPGRADEPOTENZACARBURANTE[i + 1];
            }
        }
        return -1; //Sei già al livello massimo
    }

    public int getUpgradeCarburante() {
        for (int i = 0; i < UPGRADEPOTENZACARBURANTE.length - 1; i++) {
            if (giocatore.getCarburanteMax() == UPGRADEPOTENZACARBURANTE[i] * 1000) {
                return UPGRADEPOTENZACARBURANTE[i + 1] * 1000;
            }
        }
        return -1; //Sei già al livello massimo
    }

    public boolean upgradeCarburante() {
        if (inventario.detractMonete(COSTOUPGRADE[getIDCarburante()])) {
            giocatore.setCarburanteMax(getUpgradeCarburante());
            giocatore.setCarburante(giocatore.getCarburanteMax());
            return true;
        }
        return false;
    }

    public boolean upgradePotenza() {
        if (inventario.detractMonete(COSTOUPGRADE[getIDPotenza()])) {
            giocatore.setPotenza(getUpgradePotenza());
            return true;
        }
        return false;
    }

    public int getIDCarburante() {
        for (int i = 0; i < UPGRADEPOTENZACARBURANTE.length; i++) {
            if (getUpgradeCarburante() == UPGRADEPOTENZACARBURANTE[i] * 1000) {
                return i-1;
            }
        }
        return 0;
    }

    public int getIDPotenza() {
        for (int i = 0; i < UPGRADEPOTENZACARBURANTE.length; i++) {
            if (getUpgradeCarburante() == UPGRADEPOTENZACARBURANTE[i]) {
                return i;
            }
        }
        return 0;
    }
    
    //Controllo se la texture richiesta è sbloccata
    public boolean checkTexture(int id){
        if(giocatore.getTexture(id) == 1){
            return true;
        }
        return false;
    }
    
    public boolean shopTexture(){
        return inventario.detractMonete(COSTOTEXTURE);
    }

}//End class
