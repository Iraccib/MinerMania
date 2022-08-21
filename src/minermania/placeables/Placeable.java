package minermania.placeables;

import minermania.placeables.elements.*;

public class Placeable {

    //Attributi:
    
    //Posizione (riga, colonna) di un oggetto all'interno della matrice Matrix
    private int row;
    private int column;
    
    private int hardness;
    private int hardnessMax;

    //Espressa in percentuale
    private int probability;

    private int id;

    private String audioPathName;
    
    //Metodi:

    //Costruttore
    public Placeable(int row, int column, int hardness, int id, String audioPathName) {
        this.row = row;
        this.column = column;
        this.hardness = hardness;
        if (id == Empty.ID) {
            hardness++; //+1 per evitare che la JProgressBar vada da 0 a 0 (così va da 0 a 1)
        }
        this.hardnessMax = hardness;
        this.id = id;
        this.audioPathName = audioPathName;
    }//End constructor

    public void setRowColumn(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public void setHardness(int durezza) {
        this.hardness = durezza;
    }

    public int getHardness() {
        return hardness;
    }

    public int getHardnessMax() {
        return hardnessMax;
    }

    /*
    Metodo per detrarre durezza dai materiali.
    Ritorna la durezza rimanente
     */
    public int detractHardness(int power) {
        if (power < hardness) {
            hardness = hardness - power;
        } else {
            hardness = 0;
        }

        return hardness;
    }

    public int getID() {
        return id;
    }

    public String getAudioPathName() {
        return audioPathName;
    }

}//end class
