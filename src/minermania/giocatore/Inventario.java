package minermania.giocatore;

public class Inventario {
   
    //Attributi:
    
    private int pietre;
    private int monete;
    private int diamanti;
    
    //Metodi:
    
    //Costruttore 1 per inizializzare un inventario vuoto
    public Inventario(){
        pietre = 0;
        monete = 0;
        diamanti = 0;
    }
    
    //Costruttore 2 per ripristinare lo stato di un inventario
    public Inventario(int pietre, int monete, int diamanti){
        this.pietre = pietre;
        this.monete = monete;
        this.diamanti = diamanti;
    }
    
    //_____________________________________________
    //Metodi per incrementare i singoli valori:
    public void addPietra(){
        pietre ++;
    }
    
    public void addMoneta(){
        monete ++;
    }
    
    public void addDiamante(){
        diamanti ++;
    }
    
    public void addStackMoneta(int stack){
        monete += stack;
    }
    //_____________________________________________
    
    //Azzeramento inventario
    public void reset(){
        pietre = 0;
        monete = 0;
        diamanti = 0;
    }
    
    /*
    Metodo per sottrarre pietre dall'inventario. 
    Se le pietre da sottrarre sono superiori a quelle possedute il metodo ritorna 0, altrimenti 1.
    */
    public boolean detractPietre(int pietre){
        if (pietre <= this.pietre){
            this.pietre = this.pietre - pietre;
            return true;
        }else{
            return false;
        }
    }
    
    /*
    Metodo per sottrarre monete dall'inventario. 
    Se le monete da sottrarre sono superiori a quelle possedute il metodo ritorna 0, altrimenti 1.
    */
    public boolean detractMonete(int monete){
        if (monete <= this.monete){
            this.monete = this.monete - monete;
            return true;
        }else{
            return false;
        }
    }
    
    /*
    Metodo per sottrarre diamanti dall'inventario. 
    Se i diamanti da sottrarre sono superiori a quelli posseduti il metodo ritorna 0, altrimenti 1.
    */
    public boolean detractDiamanti(int diamanti){
        if (diamanti <= this.diamanti){
            this.diamanti = this.diamanti - diamanti;
            return true;
        }else{
            return false;
        }
    }
    
    public int getPietre(){
        return pietre;
    }
    
    public int getMonete(){
        return monete;
    }
    
    public int getDiamanti(){
        return diamanti;
    }
    
}//Fine Classe
