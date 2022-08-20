package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Diamond extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int HARDNESS = 200;
    
    //Espressa in percentuale
    public static final int PROBABILITY = 5;
    
    public static final int ID = 4;
    
    //Rappresenta il valore della conversione (1)Diamante -> (20)Monete
    public static final int VALUE = 20;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Diamond(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIOPATHNAME);
    }

}//end class
