package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Terra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 100;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 60;
    
    public static final int ID = 1;
    //-----------------------------------

    //Metodi:
    public Terra() {
        super(DUREZZA, PROBABILITA, ID);
    }

    public Terra(int x, int y) {
        super(x, y, DUREZZA, PROBABILITA, ID);
    }

}//end class
