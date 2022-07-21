package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Diamante extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 200;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 4;
    
    //Rappresenta il valore della conversione (1)Diamante -> Monete
    public static final int VALORE = 20;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Diamante(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
