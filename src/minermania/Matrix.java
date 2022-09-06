package minermania;

import minermania.placeables.elements.*;
import minermania.player.*;
import minermania.placeables.Placeable;

public class Matrix {

    //Attributi:
    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    private int rows = 50;
    private int columns = 100;
    
    //Indice difficoltà: [0]facile, [1]medio, [2]difficile
    private int difficultyLevel = 0;
    //----------------------------------------------
    private int[] PDFarray;

    private Placeable[][] placeablesMatrix;

    //Array di probabilità comulativa
    private int[] CDFarray;

    //Rappresentano rispettivamente il numero di colonna e riga del blocco situato in alto a sinistra dello schermo 
    private int x;
    private int y;

    //Rappresentano rispettivamente il numero di colonna e riga del blocco situato in alto a sinistra dello schermo in cui la matrice dovrà spostarsi (utile per conferire un'animazione alla matrice)
    private int targetX;
    private int targetY;

    //Metodi:
    public Matrix() {
        x = 0;
        y = 0;
    }

    //Creazione array di probabilita comulativa
    private void createCDFarray() {
        CDFarray = new int[PDFarray.length];
        for (int i = 0; i < PDFarray.length; i++) {

            if (i != 0) {
                CDFarray[i] = CDFarray[i - 1] + PDFarray[i];
            } else {
                CDFarray[0] = PDFarray[i];
            }
        }
    }//end method createCDFarray

    //Metodo per generare un ID casuale secondo le probabilità dei diversi materiali
    private int getRandomID() {
        //Estraggo il numero di un elemento casualmente tra 0 e 100
        int nRandom = ((int) (Math.random() * 100)) % 100;

        int id = 0;

        for (int i = 0; i < PDFarray.length; i++) {
            //Controllo in quale elemento (di probabilità) entra nRandom
            if (nRandom <= CDFarray[i]) {
                id = i;
                break;
            }
        }

        return id;
    }// end method getRandomID()

    //Crea un elemento specificato da id in una precisa posizione all'interno della matrice placeablesMatrix
    public void createElement(int id, int row, int column) {

        //Controllo a quale elemento corrisponde l'id
        switch (id) {
            case Dirt.ID:
                //Terra selezionata 
                setElement(new Dirt(row, column));
                break;
            case Stone.ID:
                //Pietra selezionata
                setElement(new Stone(row, column));
                break;
            case Gold.ID:
                //Oro selezionato
                setElement(new Gold(row, column));
                break;
            case Diamond.ID:
                //Diamante selezionato
                setElement(new Diamond(row, column));
                break;
            case Bomb.ID:
                //Bomba selezionata
                setElement(new Bomb(row, column));
                break;
            case Snow.ID:
                //Neve selezionata
                setElement(new Snow(row, column));
                break;

            default:
                //Vuoto selezionata
                setElement(new Empty(row, column));
                break;
        }
    }//end method createElement()

    //Dispone gli elementi nella matrice placeablesMatrix secondo le loro probabilità
    public void createMatrix(int rows, int columns, int difficultyLevel) {
        this.rows = rows;
        this.columns = columns;
        this.difficultyLevel = difficultyLevel;
        this.PDFarray = new int[]{
            Empty.PROBABILITY[difficultyLevel], 
            Dirt.PROBABILITY[difficultyLevel], 
            Stone.PROBABILITY[difficultyLevel], 
            Gold.PROBABILITY[difficultyLevel], 
            Diamond.PROBABILITY[difficultyLevel], 
            Bomb.PROBABILITY[difficultyLevel]};
        
        placeablesMatrix = new Placeable[rows][columns]; //Inizializzazione Matrice
        createCDFarray();
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                createElement(getRandomID(), i, j);
            }
        }
    } //end method createMatrix()
    
    //Imposta la grandezza della matrice e salva la difficoltà
    public void setMatrixRowsColumns(int rows, int columns, int difficultyLevel){
        this.rows = rows;
        this.columns = columns;
        this.difficultyLevel = difficultyLevel;
        
        placeablesMatrix = new Placeable[rows][columns]; //Inizializzazione Matrice
    }

    //Inserisce un elemento all'interno della matrice placeablesMatrix
    public void setElement(Placeable element) {
        placeablesMatrix[element.getRow()][element.getColumn()] = element;
    }

    //Metodo per gestire le esplosioni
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
                        //Metodo ricorsivo per gestire più bombe nelle vicinanze
                        explosion(temp, player, inventory);
                    }
                    //Aggiungo all'inventario i blocchi rotti dall'esplosione
                    switch (tempID) {
                        case Stone.ID:
                            //Pietra colpita
                            inventory.addStones();
                            break;
                        case Gold.ID:
                            //Oro colpito
                            inventory.addMultipleCoins(Gold.VALUE);
                            break;
                        case Diamond.ID:
                            //Diamante colpito
                            inventory.addDiamonds();
                            break;
                    }
                    //L'esplosione trasforma ogni elemento in vuoto
                    setElement(new Empty(i, j));
                }
            }
        }

        //Anche la bomba viene trasformata in vuoto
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
                    //Pietra distrutta
                    inventory.addStones();
                    break;
                case Gold.ID:
                    //Oro distrutto
                    inventory.addMultipleCoins(Gold.VALUE);
                    break;
                case Diamond.ID:
                    //Diamante distrutto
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
    //Altrimenti ritorna un nuovo Placeable con id = -1
    public Placeable getPlaceable(int row, int column) {

        //Controllo se 0<=row<ROWS e se 0<=column<COLUMNS
        if (((0 <= row) && (row < rows)) && ((0 <= column) && (column < columns))) {
            //Le coordinate sono valide
            return placeablesMatrix[row][column];
        }

        //Le coordinate non sono valide, ritorno un Placeable fittizio con id = -1
        return new Placeable(row, column, 0, -1, "");
    }//end method getOggettoPosizionabile()

    //Ritorna l'intera matrice placeablesMatrix
    public Placeable[][] getPlaceablesMatrix() {
        return placeablesMatrix;
    }

    //Imposta le coordinate della matrice
    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
        this.targetX = x;
        this.targetY = y;
    }

    //Imposta le coordinate del target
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
    
    public int getDifficultyLevel(){
        return difficultyLevel;
    }
    
    public int getRows(){
        return rows;
    }
    
    public int getColumns(){
        return columns;
    }

    //Quando è notte vengono ricoperte le prime tre righe di Terra della matrice in neve
    public void setSnow(boolean isDay) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < columns; j++) {
                if (isDay) {//Se è giorno sostituisco la Neve con la Terra
                    if (placeablesMatrix[i][j].getID() == Snow.ID) {
                        createElement(Dirt.ID, i, j);
                    }
                } else {//Se è notte sostituisco la Terra con la Neve
                    if (placeablesMatrix[i][j].getID() == Dirt.ID) {
                        createElement(Snow.ID, i, j);
                    }
                }
            }
        }
    }//end method setSnow()

}//end class
