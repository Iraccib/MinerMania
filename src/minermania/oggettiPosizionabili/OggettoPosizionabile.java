package minermania.oggettiPosizionabili;

import java.awt.TexturePaint;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import minermania.oggettiPosizionabili.elementi.*;

public class OggettoPosizionabile {

    //Attributi:
    private int row;
    private int column;
    private int durezza;
    private int durezzaMax;

    //Espressa in percentuale
    private int probabilita;

    private int id;

    private String audioPathName;
    //Metodi:

    //Costruttore
    public OggettoPosizionabile(int row, int column, int durezza, int id, String audioPathName) {
        this.row = row;
        this.column = column;
        this.durezza = durezza;
        if (id == Vuoto.ID) {
            durezza++; //+1 per evitare che la JProgressBar vada da 0 a 0 (così va da 0 a 1)
        }
        this.durezzaMax = durezza;
        this.id = id;
        this.audioPathName = audioPathName;
    }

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

    public void setDurezza(int durezza) {
        this.durezza = durezza;
    }

    public int getDurezza() {
        return durezza;
    }

    public int getDurezzaMax() {
        return durezzaMax;
    }

    /*
    Metodo per detrarre durezza dai materiali.
    Ritorna la durezza rimanente
     */
    public int detractDurezza(int potenza) {
        if (potenza < durezza) {
            durezza = durezza - potenza;
        } else {
            durezza = 0;
        }

        return durezza;
    }

    public int getID() {
        return id;
    }

    public String getAudioPathName() {
        return audioPathName;
    }

}//end class
