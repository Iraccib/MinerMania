package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Empty extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int HARDNESS = 0;
    
    //Espressa in percentuale, indice difficoltà: [0]facile, [1]medio, [2]difficile
    public static final int[] PROBABILITY = {2, 2, 2};
    
    public static int ID = 0;
    //-----------------------------------

    //Metodi:
    public Empty(int row, int column) {
        super(row, column, HARDNESS, ID, "");
    }

}//end class
