package minermania.oggettiPosizionabili;

public abstract class OggettiPosizionabili {
    
    //Attributi:
    
    private int x;
    private int y;
    private int durezza;
    
    //Espressa in percentuale
    private int probabilita;
    
    private int id;
    
    //Metodi:
    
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

}//end class
