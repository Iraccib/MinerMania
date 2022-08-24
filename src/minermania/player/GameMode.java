package minermania.player;

public class GameMode{
    
    //Questa classe si occupa solo di impostare i moltiplicatori 
    //in base alla modalità di gioco selezionata

    //Attributi GameMode
    //-----------------------------------
    public static int MULTIPLIER_FUEL;

    public static int MULTIPLIER_ELEMENTS_UPGRADE;

    public static int REDUCTION_TIMER;
    //-----------------------------------

    public GameMode(boolean fastMode) {
        //In base alla modalità di gioco selezionato cambiano i moltiplicatori in gioco
        if (fastMode) {
            MULTIPLIER_FUEL = 3;
            MULTIPLIER_ELEMENTS_UPGRADE = 2;
            REDUCTION_TIMER = 2;
        } else {
            MULTIPLIER_FUEL = 1;
            MULTIPLIER_ELEMENTS_UPGRADE = 1;
            REDUCTION_TIMER = 1;
        }
    }

}
