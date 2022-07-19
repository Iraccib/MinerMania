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
    
    public static final int TEXTUREHEIGHTWIDHT = 32;
    //Metodi:
    
    //Costruttore
    public OggettoPosizionabile(int row, int column, int durezza, int id){
        this.row = row;
        this.column = column;
        this.durezza = durezza;
        this.durezzaMax = durezza;
        this.id = id;
    }
    
    public void setRowColumn(int row, int column){
        this.row = row;
        this.column = column;
    }
    
    public int getRow(){
        return row;
    }
    
    public int getColumn(){
        return column;
    }
    
    public void setDurezza(int durezza){
        this.durezza = durezza;
    }
    
    public int getDurezza(){
        return durezza;
    }

    public int getDurezzaMax(){
        return durezzaMax;
    }
    
    /*
    Metodo per detrarre durezza dai materiali.
    Ritorna la durezza rimanente
    */
    public int detractDurezza(int durezza){
        if (durezza < this.durezza){
            this.durezza = this.durezza - durezza;
            return durezza;
        }else{
            return 0;
        }
    }
    
    public int getID(){
        return id;
    }

}//end class
