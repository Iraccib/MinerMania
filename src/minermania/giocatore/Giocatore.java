package minermania.giocatore;

public class Giocatore {

    //Attributi:
    private int x;
    private int y;
    private int carburante;
    private int carburanteMax;
    private static int statusGiocatore;
    private int textureSelected = 1;
    private static int oldStatusGiocatore = 0;

    //Potenza di scavo dello strumento utilizzato (danno ai blocchi)
    private int potenza;

    //public static final String TEXTUREPATH = "./src/minermania/grafica/texture/giocatore.gif";
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/textureGiocatore/giocatore";
    public static final String STATUSGIOCATORE[] = {
        "/giocatoreStart.png",
        "/giocatoreRight.png",
        "/giocatoreLeft.png",
        "/giocatoreUp.png",
        "/giocatoreDown.png"};

    private int textureSbloccate[]; //Da aggiungere nel costruttore

    //Metodi:
    public Giocatore(int carburante, int potenza, int carburanteMax, int[] textureSbloccate) {
        this.x = 0;
        this.y = 0;
        this.carburante = carburante;
        this.potenza = potenza;
        this.carburanteMax = carburanteMax;
        this.textureSbloccate = textureSbloccate;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setCarburante(int carburante) {
        this.carburante = carburante;
    }

    public void setCarburanteMax(int carburante) {
        this.carburanteMax = carburante;
    }

    public int getCarburanteMax() {
        return carburanteMax;
    }

    public void setDirectionGiocatore(int status) {
        statusGiocatore = status;
    }

    public static int getDirectionGiocatore() {
        return statusGiocatore;
    }
    
    public void setOldDirectionGiocatore(int status) {
        oldStatusGiocatore = status;
    }

    public static int getOldDirectionGiocatore() {
        return oldStatusGiocatore;
    }

    public void setTextureSelected(int number) {
        textureSelected = number;
    }

    public int getTextureSelected() {
        return textureSelected;
    }

    /*
    Metodo per detrarre carburante. 
    Se il carburante da sottrarre è superiore a quello posseduto il metodo ritorna 0, altrimenti 1.
     */
    public boolean detractCarburante(int carb) {
        if (carb <= this.carburante) {
            this.carburante = this.carburante - carb;
            return true;
        } else {
            return false;
        }
    }

    public int getCarburante() {
        return carburante;
    }

    //Metodo per settare la potenza con gli upgrade (forse)
    public void setPotenza(int pot) {
        this.potenza = pot;
    }

    public int getPotenza() {
        return potenza;
    }

    //Restituisce l'intero array
    public int[] getTextureSbloccate() {
        return textureSbloccate;
    }

    //Restituisce il valore della texture selezionata
    public int getTexture(int id) {
        return textureSbloccate[id];
    }

    public void setTextureSbloccate(int id) {
        textureSbloccate[id] = 1;
    }

}//end class
