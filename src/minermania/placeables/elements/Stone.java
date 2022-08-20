package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Stone extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 40;
    
    //Espressa in percentuale
    public static int PROBABILITA = 21;
    
    public static final int ID = 2;
    
    //Rappresenta il valore della conversione (20)Pietra -> Monete(1)
    public static final int VALORE = 20;
    
    private static String AUDIOPATHNAME = "./src/minermania/suoni/tracce/pietra.wav";
    //-----------------------------------

    //Metodi:
    public Stone(int row, int column) {
        super(row, column, DUREZZA, ID, AUDIOPATHNAME);
    }

}//end class
