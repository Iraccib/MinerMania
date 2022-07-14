package minermania.giocatore;

public class Giocatore {
    
    //Attributi:
    
    private int x;
    private int y;
    private int carburante;
    
    //Potenza di scavo dello strumento utilizzato (danno ai blocchi)
    private int potenza;
    
    //Metodi:
    
    public Giocatore(int x, int y, int carburante, int potenza){
        this.x = x;
        this.y = y;
        this.carburante = carburante;
        this.potenza = potenza;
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
    
    public void setCarburante(int carb){
        this.carburante = carb;
    }
    
    /*
    Metodo per detrarre carburante. 
    Se il carburante da sottrarre è superiore a quello posseduto il metodo ritorna 0, altrimenti 1.
    */
    public int detractCarburante(int carb){
        if (carb <= this.carburante){
            this.carburante = this.carburante - carb;
            return 1;
        }else{
            return 0;
        }
    }
    
    public int getCarburante(){
        return carburante;
    }
    
    //Metodo per incrementare la potenza con gli upgrade (forse)
    public void setPotenza(int pot){
        this.potenza = pot;
    }
    
    public int getPotenza(){
        return potenza;
    }
    
}//end class
