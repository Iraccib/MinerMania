package minermania.graphics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.Gameplay;
import minermania.events.KeyboardEvents;
import minermania.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
    private Homepage homepage;
    private KeyboardEvents keyboardEvents;
    private Container contPane;
    private Gameplay gameplay;
    
    //Costruttore inizializza la GUI
    public MainGUI(Matrix matrix, Player player, Inventory inventory) {
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        contPane = getContentPane();
        contPane.setLayout(new BoxLayout(contPane, 1)); //Bisogna decidere il layout

        gameplay = new Gameplay(matrix, player, inventory, this);
        
        homepage = new Homepage(gameplay);
        homepage.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        
        drawingPanel.setBackground(Color.DARK_GRAY);
        drawingPanel.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        contPane.add(homepage);
        
        keyboardEvents = new KeyboardEvents(gameplay);
        addKeyListener(keyboardEvents);
        
        pack();

        setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrix matrix,Player player) {
        drawingPanel.setMatrix(matrix);
        drawingPanel.setPlayer(player);
    }
    
    //Metodo per sincronizzare il rendering tra i diversi Thread
    public static boolean isRendering(){
        return DrawingPanel.isRendering();
    }

    public void updateTopPanelFuel(int fuel, int fuelMax) {
        this.topPanel.updateCarburante(fuel, fuelMax);
    }

    public void updateTopPanelHardness(int hardness, int hardnessMax) {
        this.topPanel.updateDurezza(hardness, hardnessMax);
    }

    public void updateTopPanelInventory(int stones, int coins, int diamonds) {
        this.topPanel.updateInventario(stones, coins, diamonds);
    }

    public void setTexturePack(int id) {
        drawingPanel.setTexturesPack(id);
    }
    
    public void setVisibleDrawingPanel(){
        contPane.remove(homepage);
        
        contPane.add(topPanel);
        contPane.add(drawingPanel);
        
        topPanel.resetUI();
        
        //Porto il focus sulla schermata del gioco
        requestFocusInWindow();
        resetParameter();
    }
    
    public void setVisibleHomepage(Gameplay gameplay){
        contPane.remove(drawingPanel);
        contPane.remove(topPanel);
        
        contPane.add(homepage);
        homepage.setVisibleOptionsESC(gameplay);
    }
    
    //Ripristino i parametri contenuti nella classe keyboardEvents.java
    public void resetParameter(){
        keyboardEvents.setGameplay(gameplay);
    }

}//end class
