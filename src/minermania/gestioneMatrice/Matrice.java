package minermania.gestioneMatrice;

import minermania.oggettiPosizionabili.OggettiPosizionabili;
import minermania.oggettiPosizionabili.elementi.*;

public class Matrice {

    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    private final static int ROWS = 100;
    private final static int COLUMNS = 100;
    private final static int N_ELEMENTI = 6; //NON è inclusa la neve
    //----------------------------------------------

    //Array da 0 a 19, che rappresenta la probabilità degli elementi
    //private int[] PROBABILITA_ARRAY = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4};

    private OggettiPosizionabili matrice[][];

    
    private int[] CDF_Array;
    
    //Creazione array probabilità con METODO 2:
    public void createCDF_Array(){
        CDF_Array = new int[N_ELEMENTI];
        for(int i=0; i<N_ELEMENTI; i++){
            OggettiPosizionabili elemento = setElemento(i, 0, 0); //Forse questo metodo è da rivedere
            if(i!=0){
                CDF_Array[i] = CDF_Array[i-1] + elemento.getProbabilita();
            }else{
                CDF_Array[0] = elemento.getProbabilita();
            }
        }
    }
    
    public Matrice() {
        matrice = new OggettiPosizionabili[ROWS][COLUMNS]; //Inizializzazione Matrice
    }
       
    public int getRandomID() {
        //Estraggo il numero di un elemento casualmente tra 0 e 100
        int n_random = ((int) (Math.random() * 100)) % 100;
        
        for(int i=0; i < N_ELEMENTI; i++){
            //Controllo in quale elemento (di probabilità) entra n_random
            if(n_random <= CDF_Array[i]){ 
                return i;
            }
        }
        return -1; //Errore da gestire
    }// end method getRandomID()

    //Da sistemare
    public OggettiPosizionabili setElemento(int id, int x, int y) {

        switch (id) {
            case 1 -> {
                return new Terra(x, y);
            }
            case 2 -> {
                return new Pietra(x, y);
            }
            case 3 -> {
                return new Oro(x, y);
            }
            case 4 -> {
                return new Diamante(x, y);
            }
            case 5 -> {         
                return new Esplosivo(x, y);
            }
        }
        
        return new Vuoto(x, y);
    }

    //Creazione elementi nella matrice
    public void createMatrix() {

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                matrice[i][j] = setElemento(getRandomID(), i , j);
            }
        }
    } //end method createMatrix()
    
    //Ripristino salvataggio matrice
    public void restoreMatrix(int matrice[][]) {
        //todo
    }// end method restoreMatrix()

}//end class
