package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Empty extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int HARDNESS = 0;
    
    //Espressa in percentuale
    public static int PROBABILITY = 2;
    
    public static int ID = 0;
    //-----------------------------------

    //Metodi:
    public Empty(int row, int column) {
        super(row, column, HARDNESS, ID, "");
    }

}//end class
