package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Gold extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int HARDNESS = 100;
    
    //Espressa in percentuale
    public static int PROBABILITY = 10;
    
    public static final int ID = 3;
    
    //Rappresenta il valore della conversione (1)Oro -> (5)Monete
    public static final int VALUE = 5;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Gold(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIOPATHNAME);
    }

}//end class
