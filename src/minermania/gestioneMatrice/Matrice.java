package minermania.gestioneMatrice;

import minermania.oggettiPosizionabili.OggettoPosizionabile;
import minermania.oggettiPosizionabili.elementi.*;

public class Matrice {

    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    private final static int ROWS = 50;
    private final static int COLUMNS = 100;
    private final static int N_ELEMENTI = 6; //NON è inclusa la neve
    //----------------------------------------------

    private OggettoPosizionabile[][] matriceOggettiPosizionabili;
    private int[] CDF_Array;
    
    public Matrice() {
        matriceOggettiPosizionabili = new OggettoPosizionabile[ROWS][COLUMNS]; //Inizializzazione Matrice
        createCDF_Array();
    }
    
    //Creazione array probabilità con METODO 2:
    public void createCDF_Array(){
        CDF_Array = new int[N_ELEMENTI];
        for(int i=0; i<N_ELEMENTI; i++){
            OggettoPosizionabile elemento = createElemento(i, 0, 0); //Forse questo metodo è da rivedere
            if(i!=0){
                CDF_Array[i] = CDF_Array[i-1] + elemento.getProbabilita();
            }else{
                CDF_Array[0] = elemento.getProbabilita();
            }
        }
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

    public OggettoPosizionabile createElemento(int id, int row, int column) {

        //Scelgo un elemento in base al suo ID
        switch (id) {
            case Terra.ID -> {
                return new Terra(row, column);
            }
            case Pietra.ID -> {
                return new Pietra(row, column);
            }
            case Oro.ID -> {
                return new Oro(row, column);
            }
            case Diamante.ID -> {
                return new Diamante(row, column);
            }
            case Bomba.ID -> {         
                return new Bomba(row, column);
            }


        }
        
        return new Vuoto(row, column);
    }
    
    //Inserisce un elemento all'interno della matrice
    public void setElemento(OggettoPosizionabile elemento){
        matriceOggettiPosizionabili[elemento.getRow()][elemento.getColumn()] = elemento;
    }

    //Creazione elementi nella matrice
    public void createMatrix() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                setElemento(createElemento(getRandomID(), i , j));
            }
        }
    } //end method createMatrix()
    
    //Quando un esplosivo si trova sopra un blocco vuoto questi si scambiano di posto
    //Da sistemare (non considera il caso in cui si hanno 2 o più bombe sovrapposte)
    public void correctBombeSospese(){
        for (int i = 0; i < ROWS-1; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                
                //Cerco le bombe che si trovano sopra un blocco vuoto
                if ((getElemento(i, j).getID() == 5) && (getElemento(i+1, j).getID() == 0)){
                    //Ho individuato un esplosivo che si trova sopra un blocco vuoto
                    //Li sostituisco utilizzando un oggetto di appoggio
                    OggettoPosizionabile temp;
                    temp = matriceOggettiPosizionabili[i][j];
                    matriceOggettiPosizionabili[i][j] = matriceOggettiPosizionabili[i+1][j];
                    matriceOggettiPosizionabili[i+1][j] = temp;
                }
            }
        }
        
    }
    
    //Metodo per gestire le esplosioni.
    //Da sistemare (Non considera il caso in cui si hanno 2 o più bombe vicine)
    public void esplosione(Bomba bomba){
        int row = bomba.getRow();
        int column = bomba.getColumn();
        
        //Scandisce la matrice intorno alla bomba
        for(int i = row-1; i<=row+1; i++){
            for(int j = column-1; j<=column+1; j++){
                
                //Salvo l'elemento che si trova nella posizione (i, j).
                OggettoPosizionabile temp = getElemento(i, j);
                
                //Controllo se l'elemento ha un'ID valido
                if(temp.getID()>0){
                    //ID valido
                    //L'esplosione trasforma 
                    matriceOggettiPosizionabili[i][j] = new Vuoto(i, j);
                }
            }
        }
    }
    
    //Se le coordinate sono valide ritorna l'elemento situato nella posizione (row, column).
    //Altrimenti ritorna un nuovo OggettoPosizionabile con ID = -1
    public OggettoPosizionabile getElemento(int row, int column){
        
        //Controllo se 0<=row<ROWS e se 0<=column<COLUMNS
        if(((0<=row)&&(row<ROWS))&&((0<=column)&&(column<COLUMNS))){
            //Le coordinate sono valide
            return matriceOggettiPosizionabili[row][column];
        }
        
        //Le coordinate non sono valide
        return new OggettoPosizionabile(-1);
    }
    
    //Ripristino salvataggio matrice
    public void restoreMatrix(int matrice[][]) {
        //todo
    }// end method restoreMatrix()
    
    public OggettoPosizionabile[][] getMatrix(){
        return matriceOggettiPosizionabili;
    }
    
}//end class
