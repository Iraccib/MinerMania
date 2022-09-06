package minermania;

import minermania.events.KeyboardEvents;
import minermania.player.*;
import minermania.graphics.*;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;

public class Gameplay {

    //Attributi:
    private Matrix matrix;
    private Player player;
    private Inventory inventory;
    private MainGUI gui;
    KeyboardEvents keyboardEvents;

    //Attributi GameMode
    //-----------------------------------
    public static int MULTIPLIER_FUEL;
    public static int MULTIPLIER_ELEMENTS_UPGRADE;
    public static int REDUCTION_TIMER;
    //-----------------------------------

    public static boolean inOptions = true;

    //Metodi:
    //Costruttore 1, utile per creare un nuovo gameplay
    public Gameplay() {
        keyboardEvents = new KeyboardEvents();
        gui = new MainGUI(keyboardEvents, this);
    }

    //Costruttore 2, utile per ripristinare lo stato di un gameplay già esistente
    public Gameplay(Matrix matrix, Player player, Inventory inventory, MainGUI gui) {
        this.matrix = matrix;
        this.player = player;
        this.inventory = inventory;
        this.gui = gui;
    }

    //In base alla modalità di gioco selezionata cambiano i moltiplicatori in gioco
    public void setGameMode(boolean fastMode) {
        if (fastMode) {
            MULTIPLIER_FUEL = 3;
            MULTIPLIER_ELEMENTS_UPGRADE = 2;
            REDUCTION_TIMER = 2;
        } else {
            MULTIPLIER_FUEL = 1;
            MULTIPLIER_ELEMENTS_UPGRADE = 1;
            REDUCTION_TIMER = 1;
        }
        gui.setUpgradeCost(this);
    }//end method setGameMode()

    //Metodo per avviare una nuova partita
    public boolean newGame(int rows, int columns, int difficultyLevel) {
        matrix = new Matrix();
        matrix.createMatrix(rows, columns, difficultyLevel);

        ReadJSON readJSON = new ReadJSON();
        //leggo i valori di default
        if (!readJSON.readDefaultValue()) {
            error("<html>Si è verificato un errore nella lettura dei parametri di default.<br>Si prega di contattare gli sviluppatori.</html>");
            return false;
        }
        player = readJSON.getPlayer();
        inventory = readJSON.getInventory();

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrix.setXY((int) (matrix.getColumns() - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);

        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        player.setXY(matrix.getColumns() / 2, -1);

        refreshGUI(matrix, player);
        refreshTopPanel();

        //Setto i parametri ed avvio il gioco
        playGame();

        return true;
    }//end method newGame()

    //Si occupa di leggere il JSON del salvataggio se presente
    public boolean resumeGame() {
        ReadJSON readJSON = new ReadJSON();

        if (readJSON.readFile()) {
            matrix = readJSON.getMatrix();
            player = readJSON.getPlayer();
            inventory = readJSON.getInventory();

            //Centratura
            matrix.setXY((int) (matrix.getColumns() - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
            player.setXY(matrix.getColumns() / 2, -1);

            //Aggiorno l'intera interfaccia
            refreshGUI(matrix, player);
            refreshTopPanel();

            playGame();

        } else {
            error("<html>Si è verificato un errore nella lettura del salvataggio.<br>Si prega di contattare gli sviluppatori.</html>");
            return false;
        }

        return true;
    }//end method resumeGame()

    //Metodo per riprendere il gioco in pausa
    public void playGame() {
        keyboardEvents.setGameplay(this);
    }

    //Metodo per salvare il gioco
    public boolean saveGame() {
        WriteJSON writeJSON = new WriteJSON();
        if (!writeJSON.writeFile(matrix, inventory, player)) {
            error("<html>Si è verificato un errore durante il salvataggio.<br>Si prega di contattare gli sviluppatori.</html>");
            return false;
        }
        return true;
    }//end method saveGame()

    public Matrix getMatrix() {
        return matrix;
    }

    public void setMatrix(Matrix matrix) {
        this.matrix = matrix;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public MainGUI getGUI() {
        return gui;
    }

    public void refreshGUI(Matrix matrix, Player player) {
        gui.updateGUI(matrix, player);
    }

    public void refreshGUI(Player player) {
        gui.updateGUI(matrix, player);
    }

    public void refreshFuel() {
        gui.updateTopPanelFuel(player.getFuel(), player.getFuelMax());
    }

    public void refreshHardness(int hardness, int hardnessMax) {
        gui.updateTopPanelHardness(hardness, hardnessMax);
    }

    public void refreshInventory(int stones, int coins, int diamonds) {
        gui.updateTopPanelInventory(stones, coins, diamonds);
    }

    //Si occupa di aggiornare interamente il Top Panel
    public void refreshTopPanel() {
        gui.updateTopPanelFuel(player.getFuel(), player.getFuelMax());
        gui.updateTopPanelInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
        gui.updateTopPanelHardness(0, 100);
    }

    //Imposta la texture (materiali/giocatore) selezionata
    public void refreshTexturesPack(int id) {
        gui.setTexturePack(id);
        player.selectTexture(id);
    }

    //Metodo per resettare il gioco (solo) quando si finisce il carburante/si muore
    public void resetGame() {
        ReadJSON readJSON = new ReadJSON();

        //Leggo i valori di default
        if (!readJSON.readDefaultValue()) {
            error("<html>Si è verificato un errore nella lettura dei parametri di default.<br>Si prega di contattare gli sviluppatori.</html>");
        }
        setPlayer(readJSON.getPlayer());
        setInventory(readJSON.getInventory());

        //Creo una nuova matrice
        matrix.createMatrix(matrix.getRows(), matrix.getColumns(), matrix.getDifficultyLevel());

        //Centratura
        matrix.setXY((int) (matrix.getColumns() - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        player.setXY(matrix.getColumns() / 2, -1);

        //Aggiorno l'interfaccia
        refreshGUI(matrix, player);
        refreshTopPanel();
        playGame();
    }

    //Metodo per sincronizzare il rendering tra i diversi Thread
    public boolean isRendering() {
        return MainGUI.isRendering();
    }

    //Rende visibile le impostazioni (in game).
    public void setVisibleOptions() {
        gui.setVisibleHomepage(this);
    }

    public void setVisibileInteraction(String nameStructure) {
        gui.setVisibileWindowInteraction(this, nameStructure);
    }

    public void error(String errorMessage) {
        gui.errorMessage(errorMessage);
    }

}//end class
