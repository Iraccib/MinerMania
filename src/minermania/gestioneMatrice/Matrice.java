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
    public void restoreMatrix(int matrice[][]){ 
        //todo
    }// end method restoreMatrix()
    
    //Creazione elementi nella matrice
    public void createMatrix(){
        
        for(int i=0; i<ROWS; i++){
            for(int j=0; j<COLUMNS; j++){
                matrice[i][j] = getRandomID(); //Assegno l'ID in coordinate [i][j]
            }
        }
        
        
    } //end method createMatrix()
    
    public int getRandomID(){
        //Estraggo l'indice random di PROBABILITA_ARRAY
        int i = ((int)(Math.random()*PROBABILITA_ARRAY.length))% PROBABILITA_ARRAY.length;
        
        return PROBABILITA_ARRAY[i];
    }// end method getRandomID()
    
}//end class
