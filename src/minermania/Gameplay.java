package minermania;

import minermania.matrix.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.graphics.DrawingPanel;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import minermania.graphics.MainGUI;
import minermania.json.ReadJSON;

public class Gameplay {

    private Matrix matrice;
    private Player giocatore;
    private Inventory inventario;
    private MainGUI gui;

    public Gameplay(Matrix matrice, Player giocatore, Inventory inventario, MainGUI gui) {
        this.matrice = matrice;
        this.giocatore = giocatore;
        this.inventario = inventario;
        this.gui = gui;
    }

    public Matrix getMatrice() {
        return matrice;
    }

    public void setMatrice(Matrix matrice) {
        this.matrice = matrice;
    }

    public Player getGiocatore() {
        return giocatore;
    }

    public void setGiocatore(Player giocatore) {
        this.giocatore = giocatore;
    }

    public Inventory getInventario() {
        return inventario;
    }

    public void setInventario(Inventory inventario) {
        this.inventario = inventario;
    }

    public MainGUI getGUI() {
        return gui;
    }

    public void refreshGUI(Matrix matrice, Player giocatore) {
        gui.updateGUI(matrice, giocatore);
    }

    public void refreshCarburante(int carburante, int carburanteMax) {
        gui.updateTopPanelCarburante(carburante, carburanteMax);
    }
    
    public void refreshDurezza(int durezza, int durezzaMax) {
        gui.updateTopPanelDurezza(durezza, durezzaMax);
    }

    public void refreshInventario(int pietre, int monete, int diamanti) {
        gui.updateTopPanelInventario(pietre, monete, diamanti);
    }
    
    public void refreshTexturePack(int id){
        gui.setTexturePack(id);
        giocatore.setTextureSelected(id);
    }

    //Metodo per resettare il gioco (solo) quando si finisce il carburante
    public void resetGame() {
        ReadJSON readJSON = new ReadJSON();

        //Leggo i valori di default
        readJSON.readDefaultValue();
        setGiocatore(readJSON.getGiocatore());
        setInventario(readJSON.getInventario());

        //Creo una nuova matrice
        matrice.createMatrix();

        //Centratura
        matrice.setXY((int) (Matrix.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        giocatore.setXY(Matrix.COLUMNS / 2, -1);
        
        //Ripristino i parametri
        gui.resetParameter();
        
        //Aggiorno la GUI
        refreshGUI(matrice, giocatore);
    }
    
    //Metodo per sincronizzare il rendering tra i diversi Thread
    public boolean isRendering(){
        return MainGUI.isRendering();
    }
    
    public void setVisible(){
        gui.setVisibleGame();
    }

}
