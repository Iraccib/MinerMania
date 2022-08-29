package minermania.placeables;

import minermania.placeables.elements.*;

public class Placeable {

    //Attributi:
    //Posizione (riga, colonna) di un oggetto all'interno della matrice Matrix
    private short row;
    private short column;

    private short hardness;
    private short hardnessMax;

    //Espressa in percentuale
    private short probability;

    private short id;

    private String audioName;

    //Metodi:
    //Costruttore
    public Placeable(int row, int column, int hardness, int id, String audioPathName) {
        this.row = (short) row;
        this.column = (short) column;
        this.hardness = (short) hardness;
        if (id == Empty.ID) {
            hardness++; //+1 per evitare che la JProgressBar vada da 0 a 0 (così va da 0 a 1)
        }
        this.hardnessMax = (short) hardness;
        this.id = (short) id;
        this.audioName = audioPathName;
    }//End constructor

    public void setRowColumn(int row, int column) {
        this.row = (short) row;
        this.column = (short) column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public void setHardness(int durezza) {
        this.hardness = (short) durezza;
    }

    public int getHardness() {
        return hardness;
    }

    public int getHardnessMax() {
        return hardnessMax;
    }

    //Metodo per detrarre durezza dai materiali.
    //Ritorna la durezza rimanente
    public int detractHardness(int power) {
        if (power < hardness) {
            hardness = (short) (hardness - power);
        } else {
            hardness = 0;
        }

        return hardness;
    }

    public int getID() {
        return id;
    }

    public String getAudioName() {
        return audioName;
    }

}//end class
