package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Pietra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 40;
    
    //Espressa in percentuale
    public static int PROBABILITA = 21;
    
    public static final int ID = 2;
    
    //Rappresenta il valore della conversione (20)Pietra -> Monete(1)
    public static final int VALORE = 20;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Pietra(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
