package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Terra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 10;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 60;
    
    public static final int ID = 1;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/terra.wav";
    //-----------------------------------

    //Metodi:
    public Terra(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }
    
}//end class
