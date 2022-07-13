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
    
}//Fine Classe
