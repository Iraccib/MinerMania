package minermania.player;

public class GameMode{

    //Attributi GameMode
    //-----------------------------------
    public static int MULTIPLIER_FUEL;

    public static int MULTIPLIER_ELEMENTS_UPGRADE;

    public static int REDUCTION_TIMER;
    //-----------------------------------

    public GameMode(boolean fastMode) {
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
