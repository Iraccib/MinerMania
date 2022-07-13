package minermania.oggettiPosizionabili;

public class OggettiPosizionabili {
    
    //Attributi:
    
    private int x;
    private int y;
    protected int durezza;
    
    //Espressa in percentuale
    protected int probabilita;
    
    /* ID
    0: Vuoto
    1: Terra
    2: Pietra
    3: Oro
    4: Diamante
    5: Neve
    6: Esplosivi
    */
    protected int id;
    
    //Metodi:

    public OggettiPosizionabili(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setXY(int x, int y){
        this.x = x;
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
    
    public void setID(int id){
        this.id = id;
    }
    
    public int getID(){
        return id;
    }
    
    public void setProbabilita(int prob){
        this.probabilita = prob;
    }
    
    public int getProbabilita(){
        return probabilita;
    }
    
    

}//Fine Classe
