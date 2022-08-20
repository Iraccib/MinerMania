package minermania;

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
    public static final int[] PDFarray = {Empty.PROBABILITY,
        Dirt.PROBABILITY,
        Stone.PROBABILITY,
        Gold.PROBABILITY,
        Diamond.PROBABILITY,
        Bomb.PROBABILITY};
    //----------------------------------------------

    private Placeable[][] placeablesMatrix;
    private int[] CDFarray;

    private int x;
    private int y;

    private int targetX;
    private int targetY;

    public Matrix() {
        placeablesMatrix = new Placeable[ROWS][COLUMNS]; //Inizializzazione Matrice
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
    public void createElement(int id, int row, int column) {

        //Scelgo un elemento in base al suo ID
        switch (id) {
            case Dirt.ID:
                setElement(new Dirt(row, column));
                break;
            case Stone.ID:
                setElement(new Stone(row, column));
                break;
            case Gold.ID:
                setElement(new Gold(row, column));
                break;
            case Diamond.ID:
                setElement(new Diamond(row, column));
                break;
            case Bomb.ID:
                setElement(new Bomb(row, column));
                break;
            case Snow.ID:
                setElement(new Snow(row, column));
                break;

            default:
                setElement(new Empty(row, column));
                break;
        }
    }

    //Inserisce un elemento all'interno della matrice
    public void setElement(Placeable element) {
        placeablesMatrix[element.getRow()][element.getColumn()] = element;
    }

    //Creazione elementi nella matrice
    public void createMatrix() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                createElement(getRandomID(), i, j);
            }
        }
        setNeve();
    } //end method createMatrix()

    //Metodo per gestire le esplosioni.
    //Restituisce true se muore il personaggio
    public boolean explosion(Placeable element, Player player, Inventory inventory) {
        boolean isDead = false;
        int row = element.getRow();
        int column = element.getColumn();

        //Scandisce la matrice intorno alla bomba
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = column - 1; j <= column + 1; j++) {

                //Salvo l'elemento che si trova nella posizione (i, j).
                Placeable temp = getPlaceable(i, j);
                int tempID = temp.getID();

                //Controllo se il giocatore è dentro il raggio d'azione della bomba
                if (i == player.getY() && j == player.getX()) {
                    //Muore il giocatore
                    isDead = true;
                }

                //Controllo se l'elemento ha un'ID valido
                if (tempID > 0) {
                    //Controllo la presenza di ulteriori bombe (escludendo quella appena accesa)
                    if (tempID == Bomb.ID && (temp.getRow() != row || temp.getColumn() != column)) {
                        //Gestione più bombe vicino
                        explosion(temp, player, inventory);
                    }
                    //Aggiungo all'inventario i blocchi rotti dall'esplosione
                    switch (tempID) {
                        case Stone.ID:
                            inventory.addStone();
                            break;
                        case Gold.ID:
                            inventory.addMultipleCoins(Gold.VALUE);
                            break;
                        case Diamond.ID:
                            inventory.addDiamonds();
                            break;
                    }
                    //L'esplosione trasforma ogni elemento in vuoto
                    setElement(new Empty(i, j));
                }
            }
        }
        createElement(0, element.getRow(), element.getColumn());
        return isDead;
    } //End method esplosione()

    //Il metodo colpisce a livello logico il blocco
    //Restituisce true se il giocatore sta colpendo un blocco vuoto o se lo distrugge, (true -> viene spostata la matrice)
    public boolean hitElement(Placeable element, int playerPower, Inventory inventory) {

        //Controllo se sto colpendo un blocco vuoto/bomba già accesa
        if (element.getHardness() == 0) {
            return true;
        }

        //Calcolo la durezza residua dell'elemento
        if (element.detractHardness(playerPower) == 0) {
            //Aggiungo l'elemento scavato nell'inventario
            switch (element.getID()) {
                case Stone.ID:
                    inventory.addStone();
                    break;
                case Gold.ID:
                    inventory.addMultipleCoins(Gold.VALUE);
                    break;
                case Diamond.ID:
                    inventory.addDiamonds();
                    break;
            }
            //Sostituisco il blocco con l'elemento vuoto
            createElement(0, element.getRow(), element.getColumn());
            return true; //blocco rotto
        }

        return false;
    }//end method hitElemento()

    //Se le coordinate sono valide ritorna l'elemento situato nella posizione (row, column).
    //Altrimenti ritorna un nuovo OggettoPosizionabile con ID = -1
    public Placeable getPlaceable(int row, int column) {

        //Controllo se 0<=row<ROWS e se 0<=column<COLUMNS
        if (((0 <= row) && (row < ROWS)) && ((0 <= column) && (column < COLUMNS))) {
            //Le coordinate sono valide
            return placeablesMatrix[row][column];
        }

        //Le coordinate non sono valide, ritorno un elemento fittizio con id = -1
        return new Placeable(row, column, 0, -1, "");
    }//end method getOggettoPosizionabile()

    public Placeable[][] getMatriceOggettiPosizionabili() {
        return placeablesMatrix;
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
                createElement(Snow.ID, i, j);
            }
        }
    }

}//end class
