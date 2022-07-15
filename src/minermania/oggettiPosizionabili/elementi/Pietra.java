package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Pietra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 120;
    
    //Espressa in percentuale
    public static int PROBABILITA = 15;
    
    public static final int ID = 2;
    //-----------------------------------

    //Metodi:
    public Pietra() {
        super(DUREZZA, PROBABILITA, ID);
    }

    public Pietra(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID);
    }

}//end class
