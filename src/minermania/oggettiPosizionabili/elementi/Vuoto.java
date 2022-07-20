package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Vuoto extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 0;
    
    //Espressa in percentuale
    public static int PROBABILITA = 2;
    
    public static int ID = 0;
    //-----------------------------------

    //Metodi:
    public Vuoto(int row, int column) {
        super(row, column, DUREZZA, ID, "");
    }

}//end class
