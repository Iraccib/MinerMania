package minermania;

import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.grafica.DrawingPanel;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import minermania.grafica.MainGUI;
import minermania.json.ReadJSON;

public class Gameplay {

    private Matrice matrice;
    private Giocatore giocatore;
    private Inventario inventario;
    private MainGUI gui;

    public Gameplay(Matrice matrice, Giocatore giocatore, Inventario inventario, MainGUI gui) {
        this.matrice = matrice;
        this.giocatore = giocatore;
        this.inventario = inventario;
        this.gui = gui;
    }

    public Matrice getMatrice() {
        return matrice;
    }

    public void setMatrice(Matrice matrice) {
        this.matrice = matrice;
    }

    public Giocatore getGiocatore() {
        return giocatore;
    }

    public void setGiocatore(Giocatore giocatore) {
        this.giocatore = giocatore;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public MainGUI getGUI() {
        return gui;
    }

    public void refreshGUI(Matrice matrice, Giocatore giocatore) {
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
        matrice.setXY((int) (Matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        giocatore.setXY(Matrice.COLUMNS / 2, -1);
        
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
