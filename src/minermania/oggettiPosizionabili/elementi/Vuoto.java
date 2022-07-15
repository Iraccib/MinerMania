package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Vuoto extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 0;
    
    //Espressa in percentuale
    public static int PROBABILITA = 5;
    
    public static int ID = 0;
    //-----------------------------------

    //Metodi:
    public Vuoto() {
        super(DUREZZA, PROBABILITA, ID);
    }

    public Vuoto(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID);
    }

}//end class
