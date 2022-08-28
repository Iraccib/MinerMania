package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Snow extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int HARDNESS = 10;
    
    //Espressa in percentuale, indice difficoltà: [0]facile, [1]medio, [2]difficile
    public static final int[] PROBABILITY = {0, 0, 0};
    
    public static final int ID = 6;
    
    public static String AUDIONAME = "snow.wav";
    
    public static String TEXTURENAME = "snow.png";
    //-----------------------------------

    //Metodi:
    public Snow(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIONAME);
    }

}//end class
