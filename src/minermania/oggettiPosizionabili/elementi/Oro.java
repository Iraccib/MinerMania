package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Oro extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 100;
    
    //Espressa in percentuale
    public static int PROBABILITA = 10;
    
    public static final int ID = 3;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Oro(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
