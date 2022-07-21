package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Bomba extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 1;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 2;
    
    public static final int ID = 5;
    
    public static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/accensioneBomba.wav";
    
    public static String AUDIOESPLOSIONEPATHNAME = "./src/minermania/suoni/tracce/esplosioneBomba.wav";
    //-----------------------------------
    
    private boolean acceso = false;
    
    //Metodi:
    public Bomba(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }
    
    public void setStatusBomba(boolean status){
        acceso = status;
    }
    
    public boolean getStatusBomba(){
        return acceso;
    }

}//end class
