package minermania.oggettiPosizionabili;

/**
 *
 * @author Dario Biccari
 */
public class OggettiPosizionabili {
    private int x;
    private int y;
    protected int durezza;
    protected int probabilita;
    protected int id;

    public OggettiPosizionabili(int x, int y, int durezza, int probabilita, int id) {
        this.x = x;
        this.y = y;
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
    }
    
    public void setX(int x){
        this.x = x;
    }
    
    public void setY(int y){
        this.y = y;
    }
    
    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }
    
    public void setDurezza(int dur){
        this.durezza = dur;
    }
    
    public int getDurezza(){
        return durezza;
    }
    
    public int getID(){
        return id;
    }
    
    public int getProbabilita(){
        return probabilita;
    }
    
        
    
}
