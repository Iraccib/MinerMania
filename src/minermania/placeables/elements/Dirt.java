package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Dirt extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int HARDNESS = 10;
    
    //Espressa in percentuale
    public static final int PROBABILITY = 60;
    
    public static final int ID = 1;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/terra.wav";
    //-----------------------------------

    //Metodi:
    public Dirt(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIOPATHNAME);
    }
    
}//end class
