package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Stone extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int HARDNESS = 40;
    
    //Espressa in percentuale
    public static int PROBABILITY = 21;
    
    public static final int ID = 2;
    
    //Rappresenta il valore della conversione (20)Pietra -> (1)Monete
    public static final int VALUE = 20;
    
    public static String AUDIONAME = "stone.wav";
    
    public static String TEXTURENAME = "stone.png";
    //-----------------------------------

    //Metodi:
    public Stone(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIONAME);
    }

}//end class
