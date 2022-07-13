package minermania.gestioneMatrice;


public class Matrice {
    
    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    private final static int ROWS = 100;
    private final static int COLUMNS = 100;
    
    //Array da 0 a 19, che rappresenta la probabilità degli elementi
    private final static int[] PROBABILITA_ARRAY = {0, 1 , 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4};
    
    private int matrice[][];
    
    public Matrice(){
        matrice = new int [ROWS][COLUMNS]; //Inizializzazione Matrice
    }
    
    //Ripristino salvataggio matrice
    public void restore(int matrice[][]){ 
        //todo
    }
    
    //Creazione elementi nella matrice
    public void create(){
        
    }
    
}//end class
