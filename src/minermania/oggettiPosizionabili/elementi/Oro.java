package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Oro extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 200;
    
    //Espressa in percentuale
    public static int PROBABILITA = 10;
    
    public static final int ID = 3;
    //-----------------------------------

    //Metodi:
    public Oro() {
        super(DUREZZA, PROBABILITA, ID);
    }

    public Oro(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID);
    }

}//end class
