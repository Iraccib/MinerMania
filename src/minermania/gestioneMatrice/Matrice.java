package minermania.gestioneMatrice;

import minermania.Gameplay;
import minermania.eventi.PopUp;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import minermania.oggettiPosizionabili.elementi.*;

public class Matrice {

    //----------------------------------------------
    // STATIC FIELDS
    //----------------------------------------------
    public final static int ROWS = 50;
    public final static int COLUMNS = 100;
    public static final int[] PDFarray = {Vuoto.PROBABILITA,
        Terra.PROBABILITA,
        Pietra.PROBABILITA,
        Oro.PROBABILITA,
        Diamante.PROBABILITA,
        Bomba.PROBABILITA};
    //----------------------------------------------

    private OggettoPosizionabile[][] matriceOggettiPosizionabili;
    private int[] CDFarray;

    private int x;
    private int y;

    private int targetX;
    private int targetY;

    public Matrice() {
        matriceOggettiPosizionabili = new OggettoPosizionabile[ROWS][COLUMNS]; //Inizializzazione Matrice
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
            case Terra.ID:
                setElemento(new Terra(row, column));
                break;
            case Pietra.ID:
                setElemento(new Pietra(row, column));
                break;
            case Oro.ID:
                setElemento(new Oro(row, column));
                break;
            case Diamante.ID:
                setElemento(new Diamante(row, column));
                break;
            case Bomba.ID:
                setElemento(new Bomba(row, column));
                break;
            case Neve.ID:
                setElemento(new Neve(row, column));
                break;

            default:
                setElemento(new Vuoto(row, column));
                break;
        }
    }

    //Inserisce un elemento all'interno della matrice
    public void setElemento(OggettoPosizionabile elemento) {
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
    public boolean esplosione(OggettoPosizionabile elemento, Giocatore giocatore, Inventario inventario) {
        boolean isDead = false;
        int row = elemento.getRow();
        int column = elemento.getColumn();

        //Scandisce la matrice intorno alla bomba
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = column - 1; j <= column + 1; j++) {

                //Salvo l'elemento che si trova nella posizione (i, j).
                OggettoPosizionabile temp = getOggettoPosizionabile(i, j);
                int tempID = temp.getID();

                //Controllo se il giocatore è dentro il raggio d'azione della bomba
                if (i == giocatore.getY() && j == giocatore.getX()) {
                    //Muore il giocatore
                    isDead = true;
                }

                //Controllo se l'elemento ha un'ID valido
                if (tempID > 0) {
                    //Controllo la presenza di ulteriori bombe (escludendo quella appena accesa)
                    if (tempID == Bomba.ID && (temp.getRow() != row || temp.getColumn() != column)) {
                        //Gestione più bombe vicino
                        esplosione(temp, giocatore, inventario);
                    }
                    //Aggiungo all'inventario i blocchi rotti dall'esplosione
                    switch (tempID) {
                        case Pietra.ID:
                            inventario.addPietra();
                            break;
                        case Oro.ID:
                            inventario.addStackMoneta(Oro.VALORE);
                            break;
                        case Diamante.ID:
                            inventario.addDiamante();
                            break;
                    }
                    //L'esplosione trasforma ogni elemento in vuoto
                    setElemento(new Vuoto(i, j));
                }
            }
        }
        createElemento(0, elemento.getRow(), elemento.getColumn());
        return isDead;
    } //End method esplosione()

    //Il metodo colpisce a livello logico il blocco
    //Restituisce true se il giocatore sta colpendo un blocco vuoto o se lo distrugge, (true -> viene spostata la matrice)
    public boolean hitElemento(OggettoPosizionabile elemento, int potenzaGiocatore, Inventario inventario) {

        //Controllo se sto colpendo un blocco vuoto/bomba già accesa
        if (elemento.getDurezza() == 0) {
            return true;
        }

        //Calcolo la durezza residua dell'elemento
        if (elemento.detractDurezza(potenzaGiocatore) == 0) {
            //Aggiungo l'elemento scavato nell'inventario
            switch (elemento.getID()) {
                case Pietra.ID:
                    inventario.addPietra();
                    break;
                case Oro.ID:
                    inventario.addStackMoneta(Oro.VALORE);
                    break;
                case Diamante.ID:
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
    public OggettoPosizionabile getOggettoPosizionabile(int row, int column) {

        //Controllo se 0<=row<ROWS e se 0<=column<COLUMNS
        if (((0 <= row) && (row < ROWS)) && ((0 <= column) && (column < COLUMNS))) {
            //Le coordinate sono valide
            return matriceOggettiPosizionabili[row][column];
        }

        //Le coordinate non sono valide, ritorno un elemento fittizio con id = -1
        return new OggettoPosizionabile(row, column, 0, -1, "");
    }//end method getOggettoPosizionabile()

    public OggettoPosizionabile[][] getMatriceOggettiPosizionabili() {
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
                createElemento(Neve.ID, i, j);
            }
        }
    }

}//end class
