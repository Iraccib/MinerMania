package minermania.oggettiPosizionabili;

public class OggettoPosizionabile {
    
    //Attributi:
    
    private int x;
    private int y;
    private int durezza;
    
    //Espressa in percentuale
    private int probabilita;
    
    private int id;
    
    //Metodi:
    
    //Costruttore 1
    public OggettoPosizionabile(int x, int y, int durezza, int probabilita, int id){
        this.x = x;
        this.y = y;
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
    }
    
    //Costruttore 2
    public OggettoPosizionabile(int durezza, int probabilita, int id){
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
    }
    
    //Costruttore 3
    public OggettoPosizionabile(int id){
        this.id = id;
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

}//end class
