package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Diamond extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int HARDNESS = 200;
    
    //Espressa in percentuale, indice difficoltà: [0]facile, [1]medio, [2]difficile
    public static final int[] PROBABILITY = {5, 3, 1};
    
    public static final int ID = 4;
    
    //Rappresenta il valore della conversione (1)Diamante -> (20)Monete
    public static final int VALUE = 20;
    
    public static String AUDIONAME = "stone.wav";
    
    public static String TEXTURENAME = "diamond.png";
    //-----------------------------------

    //Metodi:
    public Diamond(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIONAME);
    }

}//end class
