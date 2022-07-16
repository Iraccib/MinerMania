package minermania.oggettiPosizionabili;

import java.awt.TexturePaint;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class OggettoPosizionabile {
    
    //Attributi:
    
    private int row;
    private int column;
    private int durezza;
    
    //Espressa in percentuale
    private int probabilita;
    
    private int id;
    
    private String texturePath;
    
    private static final int TEXTUREHEIGHTWIDHT = 32;
    //Metodi:
    
    //Costruttore
    public OggettoPosizionabile(int row, int column, int durezza, int probabilita, int id, String texturePath){
        this.row = row;
        this.column = column;
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
        this.texturePath = texturePath;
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
    
    public int getProbabilita(){
        return probabilita;
    }
    
    public BufferedImage getTexture(){
        
        try{
            BufferedImage texture = ImageIO.read(new File(texturePath));
            return texture;
        }catch(IOException e){
            return new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
        }
    }

}//end class
