package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Diamante extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 250;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 4;
    //-----------------------------------

    //Metodi:
    public Diamante() {
        super(DUREZZA, PROBABILITA, ID);
    }

    public Diamante(int x, int y) {
        super(x, y, DUREZZA, PROBABILITA, ID);
    }

}//end class
