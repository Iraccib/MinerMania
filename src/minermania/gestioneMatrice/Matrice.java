package minermania.gestioneMatrice;

import minermania.oggettiPosizionabili.OggettiPosizionabili;
import minermania.oggettiPosizionabili.elementi.*;

public class Matrice {

    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    private final static int ROWS = 100;
    private final static int COLUMNS = 100;
    //----------------------------------------------

    //Array da 0 a 19, che rappresenta la probabilità degli elementi
    private int[] PROBABILITA_ARRAY = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4};

    private OggettiPosizionabili matrice[][];

    public Matrice() {
        matrice = new OggettiPosizionabili[ROWS][COLUMNS]; //Inizializzazione Matrice
    }

    //Ripristino salvataggio matrice
    public void restoreMatrix(int matrice[][]) {
        //todo
    }// end method restoreMatrix()

    //Creazione elementi nella matrice
    public void createMatrix() {

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {


                /*
                matrice[i][j].setXY(i,j);
                matrice[i][j].setID(getRandomID()); //Assegno l'ID in coordinate [i][j]
                 */
            }
        }

    } //end method createMatrix()

    public int getRandomID() {
        //Estraggo l'indice random di PROBABILITA_ARRAY
        int i = ((int) (Math.random() * PROBABILITA_ARRAY.length)) % PROBABILITA_ARRAY.length;

        return PROBABILITA_ARRAY[i];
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
            case 6 -> {         
                return new Esplosivo(x, y);
            }
        }
        
        return new Vuoto(x, y);
    }

}//end class
