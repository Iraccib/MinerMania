package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Gold extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 100;
    
    //Espressa in percentuale
    public static int PROBABILITA = 10;
    
    public static final int ID = 3;
    
    //Rappresenta il valore della conversione (1)Oro -> Monete
    public static final int VALORE = 5;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Gold(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
