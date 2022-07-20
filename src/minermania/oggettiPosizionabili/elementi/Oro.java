package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Oro extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 100;
    
    //Espressa in percentuale
    public static int PROBABILITA = 10;
    
    public static final int ID = 3;
    //-----------------------------------

    //Metodi:
    public Oro(int row, int column) {
        super(row, column, DUREZZA, ID);
    }

}//end class
