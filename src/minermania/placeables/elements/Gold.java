package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Gold extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int HARDNESS = 100;
    
    //Espressa in percentuale, indice difficoltà: facile, medio, difficile
    public static final int[] PROBABILITY = {10, 6, 3};
    
    public static final int ID = 3;
    
    //Rappresenta il valore della conversione (1)Oro -> (5)Monete
    public static final int VALUE = 5;
    
    public static String AUDIONAME = "stone.wav";
    
    public static String TEXTURENAME = "gold.png";
    //-----------------------------------

    //Metodi:
    public Gold(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIONAME);
    }

}//end class
