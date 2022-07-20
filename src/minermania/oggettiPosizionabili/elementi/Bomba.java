package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Bomba extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 0;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 2;
    
    public static final int ID = 5;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/accensioneBomba.wav";
    
    public static String AUDIOESPLOSIONEPATHNAME = "./src/minermania/suoni/tracce/esplosioneBomba.wav";
    
    private static boolean accesa;
    //-----------------------------------

    //Metodi:
    public Bomba(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
        accesa = false;
    }
    
    public boolean isAccesa(){
        return accesa;
    }
    
    public void accendi(){
        accesa = true;
    }
    
    public void spegni(){
        accesa = false;
    }

}//end class
