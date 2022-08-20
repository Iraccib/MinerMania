package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Bomb extends Placeable {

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
    public Bomb(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }
    
    public void setStatusBomba(boolean status){
        acceso = status;
    }
    
    public boolean getStatusBomba(){
        return acceso;
    }

}//end class
