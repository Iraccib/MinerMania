package minermania.matrix;

import minermania.placeables.elements.Gold;
import minermania.placeables.elements.Diamond;
import minermania.placeables.elements.Dirt;
import minermania.placeables.elements.Stone;
import minermania.placeables.elements.Empty;
import minermania.placeables.elements.Snow;
import minermania.placeables.elements.Bomb;
import minermania.Gameplay;
import minermania.events.PopUp;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.placeables.Placeable;

public class Matrix {

    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    public final static int ROWS = 50;
    public final static int COLUMNS = 100;
    public static final int[] PDFarray = {Empty.PROBABILITA,
        Dirt.PROBABILITA,
        Stone.PROBABILITA,
        Gold.PROBABILITA,
        Diamond.PROBABILITA,
        Bomb.PROBABILITA};
    //----------------------------------------------

    private Placeable[][] matriceOggettiPosizionabili;
    private int[] CDFarray;

    private int x;
    private int y;

    private int targetX;
    private int targetY;

    public Matrix() {
        matriceOggettiPosizionabili = new Placeable[ROWS][COLUMNS]; //Inizializzazione Matrice
        createCDFarray();
        x = 0;
        y = 0;
    }

    //Creazione array di probabilita comulativa (Metodo 2)
    public void createCDFarray() {
        CDFarray = new int[PDFarray.length];
        for (int i = 0; i < PDFarray.length; i++) {

            if (i != 0) {
                CDFarray[i] = CDFarray[i - 1] + PDFarray[i];
            } else {
                CDFarray[0] = PDFarray[i];
            }
        }
    }

    public int getRandomID() {
        //Estraggo il numero di un elemento casualmente tra 0 e 100
        int n_random = ((int) (Math.random() * 100)) % 100;

        for (int i = 0; i < PDFarray.length; i++) {
            //Controllo in quale elemento (di probabilità) entra n_random
            if (n_random <= CDFarray[i]) {
                return i;
            }
        }
        return -1; //Errore da gestire
    }// end method getRandomID()

    //Crea un elemento specificato da id in una precisa posizione all'interno della matriceOggettiPosizionabili
    public void createElemento(int id, int row, int column) {

        //Scelgo un elemento in base al suo ID
        switch (id) {
            case Dirt.ID:
                setElemento(new Dirt(row, column));
                break;
            case Stone.ID:
                setElemento(new Stone(row, column));
                break;
            case Gold.ID:
                setElemento(new Gold(row, column));
                break;
            case Diamond.ID:
                setElemento(new Diamond(row, column));
                break;
            case Bomb.ID:
                setElemento(new Bomb(row, column));
                break;
            case Snow.ID:
                setElemento(new Snow(row, column));
                break;

            default:
                setElemento(new Empty(row, column));
                break;
        }
    }

    //Inserisce un elemento all'interno della matrice
    public void setElemento(Placeable elemento) {
        matriceOggettiPosizionabili[elemento.getRow()][elemento.getColumn()] = elemento;
    }

    //Creazione elementi nella matrice
    public void createMatrix() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                createElemento(getRandomID(), i, j);
            }
        }
        setNeve();
    } //end method createMatrix()

    //Metodo per gestire le esplosioni.
    //Restituisce true se muore il personaggio
    public boolean esplosione(Placeable elemento, Player giocatore, Inventory inventario) {
        boolean isDead = false;
        int row = elemento.getRow();
        int column = elemento.getColumn();

        //Scandisce la matrice intorno alla bomba
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = column - 1; j <= column + 1; j++) {

                //Salvo l'elemento che si trova nella posizione (i, j).
                Placeable temp = getOggettoPosizionabile(i, j);
                int tempID = temp.getID();

                //Controllo se il giocatore è dentro il raggio d'azione della bomba
                if (i == giocatore.getY() && j == giocatore.getX()) {
                    //Muore il giocatore
                    isDead = true;
                }

                //Controllo se l'elemento ha un'ID valido
                if (tempID > 0) {
                    //Controllo la presenza di ulteriori bombe (escludendo quella appena accesa)
                    if (tempID == Bomb.ID && (temp.getRow() != row || temp.getColumn() != column)) {
                        //Gestione più bombe vicino
                        esplosione(temp, giocatore, inventario);
                    }
                    //Aggiungo all'inventario i blocchi rotti dall'esplosione
                    switch (tempID) {
                        case Stone.ID:
                            inventario.addPietra();
                            break;
                        case Gold.ID:
                            inventario.addStackMoneta(Gold.VALORE);
                            break;
                        case Diamond.ID:
                            inventario.addDiamante();
                            break;
                    }
                    //L'esplosione trasforma ogni elemento in vuoto
                    setElemento(new Empty(i, j));
                }
            }
        }
        createElemento(0, elemento.getRow(), elemento.getColumn());
        return isDead;
    } //End method esplosione()

    //Il metodo colpisce a livello logico il blocco
    //Restituisce true se il giocatore sta colpendo un blocco vuoto o se lo distrugge, (true -> viene spostata la matrice)
    public boolean hitElemento(Placeable elemento, int potenzaGiocatore, Inventory inventario) {

        //Controllo se sto colpendo un blocco vuoto/bomba già accesa
        if (elemento.getDurezza() == 0) {
            return true;
        }

        //Calcolo la durezza residua dell'elemento
        if (elemento.detractDurezza(potenzaGiocatore) == 0) {
            //Aggiungo l'elemento scavato nell'inventario
            switch (elemento.getID()) {
                case Stone.ID:
                    inventario.addPietra();
                    break;
                case Gold.ID:
                    inventario.addStackMoneta(Gold.VALORE);
                    break;
                case Diamond.ID:
                    inventario.addDiamante();
                    break;
            }
            //Sostituisco il blocco con l'elemento vuoto
            createElemento(0, elemento.getRow(), elemento.getColumn());
            return true; //blocco rotto
        }

        return false;
    }//end method hitElemento()

    //Se le coordinate sono valide ritorna l'elemento situato nella posizione (row, column).
    //Altrimenti ritorna un nuovo OggettoPosizionabile con ID = -1
    public Placeable getOggettoPosizionabile(int row, int column) {

        //Controllo se 0<=row<ROWS e se 0<=column<COLUMNS
        if (((0 <= row) && (row < ROWS)) && ((0 <= column) && (column < COLUMNS))) {
            //Le coordinate sono valide
            return matriceOggettiPosizionabili[row][column];
        }

        //Le coordinate non sono valide, ritorno un elemento fittizio con id = -1
        return new Placeable(row, column, 0, -1, "");
    }//end method getOggettoPosizionabile()

    public Placeable[][] getMatriceOggettiPosizionabili() {
        return matriceOggettiPosizionabili;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
        this.targetX = x;
        this.targetY = y;
    }

    public void setTargetXY(int targetX, int targetY) {
        this.targetX = targetX;
        this.targetY = targetY;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getTargetX() {
        return targetX;
    }

    public int getTargetY() {
        return targetY;
    }

    //Metodo per 
    public void setNeve() {
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                createElemento(Snow.ID, i, j);
            }
        }
    }

}//end class
