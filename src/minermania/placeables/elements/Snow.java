package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Snow extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 10;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 0;
    
    public static final int ID = 6;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/terra.wav";
    //-----------------------------------

    //Metodi:
    public Snow(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
