package minermania.graphics;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.Gameplay;
import minermania.events.KeyboardEvents;
import minermania.Matrix;
import minermania.player.Player;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
    private Homepage homepage;
    private Container contPane;
    private Gameplay gameplay;
    
    //Costruttore inizializza la GUI
    public MainGUI(KeyboardEvents keyboardEvents, Gameplay gameplay) {
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        contPane = getContentPane();
        contPane.setLayout(new BoxLayout(contPane, 1)); //Bisogna decidere il layout
        
        this.gameplay = gameplay;
        
        homepage = new Homepage(gameplay, this);
        homepage.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        drawingPanel.setBackground(Color.DARK_GRAY);
        drawingPanel.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        contPane.add(homepage);
        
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
        
        updateGUI(gameplay.getMatrix(), gameplay.getPlayer());
    }
    
    public void setVisibleHomepage(Gameplay gameplay){
        contPane.remove(drawingPanel);
        contPane.remove(topPanel);
        
        contPane.add(homepage);
        homepage.setVisibleOptionsESC(gameplay);
    }
}//end class
