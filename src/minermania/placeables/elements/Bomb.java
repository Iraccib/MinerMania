package minermania.placeables.elements;

import minermania.placeables.Placeable;

public class Bomb extends Placeable {

    //Parametri materiale:
    //-----------------------------------
    public static final int HARDNESS = 1;
    
    //Espressa in percentuale, indice difficoltà: [0]facile, [1]medio, [2]difficile
    public static final int[] PROBABILITY = {3, 2, 1};
    
    public static final int ID = 5;
    
    public static String AUDIOIGNITIONNAME = "ignition.wav";
    
    public static String AUDIOEXPLOSIONNAME = "explosion.wav";
    
    public static String TEXTURENAME = "bomb.png";
    //-----------------------------------
    
    //true -> la bomba è accesa e sta per esplodere
    //false -> la bomba è spenta
    private boolean status = false;
    
    //Metodi:
    public Bomb(int row, int column) {
        super(row, column, HARDNESS, ID, AUDIOIGNITIONNAME);
    }
    
    public void setBombStatus(boolean status){
        this.status = status;
    }
    
    public boolean getBombStatus(){
        return status;
    }

}//end class
