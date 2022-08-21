package minermania;

import minermania.player.*;
import minermania.graphics.*;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import minermania.json.ReadJSON;

public class Gameplay {

    //Attributi:
    
    private Matrix matrix;
    private Player player;
    private Inventory inventory;
    private MainGUI gui;
    
    //Metodi:

    public Gameplay(Matrix matrix, Player player, Inventory inventory, MainGUI gui) {
        this.matrix = matrix;
        this.player = player;
        this.inventory = inventory;
        this.gui = gui;
    }

    public Matrix getMatrix() {
        return matrix;
    }

    public void setMatrix(Matrix matrix ){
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

    public void refreshFuel(int fuel, int fuelMax) {
        gui.updateTopPanelFuel(fuel, fuelMax);
    }
    
    public void refreshHardness(int hardness, int hardnessMax) {
        gui.updateTopPanelHardness(hardness, hardnessMax);
    }

    public void refreshInventory(int stones, int coins, int diamonds) {
        gui.updateTopPanelInventory(stones, coins, diamonds);
    }
    
    public void refreshTopPanel(){
        gui.updateTopPanelFuel(player.getFuel(), player.getFuelMax());
        gui.updateTopPanelInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
        gui.updateTopPanelHardness(0, 100);
    }
    
    public void refreshTexturesPack(int id){
        gui.setTexturePack(id);
        player.selectTexture(id);
    }

    //Metodo per resettare il gioco (solo) quando si finisce il carburante
    public void resetGame() {
        ReadJSON readJSON = new ReadJSON();

        //Leggo i valori di default
        readJSON.readDefaultValue();
        setPlayer(readJSON.getPlayer());
        setInventory(readJSON.getInventory());

        //Creo una nuova matrice
        matrix.createMatrix();

        //Centratura
        matrix.setXY((int) (Matrix.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        player.setXY(Matrix.COLUMNS / 2, -1);
        
        //Ripristino i parametri
        gui.resetParameter();
        
        //Aggiorno la GUI
        refreshGUI(matrix, player);
        refreshTopPanel();
    }
    
    //Metodo per sincronizzare il rendering tra i diversi Thread
    public boolean isRendering(){
        return MainGUI.isRendering();
    }
    
    public void setVisibleGame(){
        gui.setVisibleDrawingPanel();
    }
    
    public void setVisibleOptions(){
        gui.setVisibleHomepage(this);
    }

}//end class
