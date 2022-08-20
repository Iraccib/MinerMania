package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Diamond extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 200;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 4;
    
    //Rappresenta il valore della conversione (1)Diamante -> Monete
    public static final int VALORE = 20;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Diamond(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
