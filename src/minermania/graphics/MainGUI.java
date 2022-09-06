package minermania.graphics;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import minermania.Gameplay;
import minermania.events.KeyboardEvents;
import minermania.Matrix;
import static minermania.Gameplay.inOptions;
import minermania.player.Player;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
    private Homepage homepage;
    private Gameplay gameplay;
    private WindowInteraction windowInteraction;
    
    private JLayeredPane layeredPane;
    
    public static final int HEIGHT_TOP_PANEL= 40;

    //Costruttore inizializza la GUI
    public MainGUI(KeyboardEvents keyboardEvents, Gameplay gameplay) {
        
        super("MinerMania");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        this.setLayout(null);
        this.setResizable(false);
        
        
        this.gameplay = gameplay;
        
        homepage = new Homepage(gameplay, this);
        windowInteraction = new WindowInteraction(this);
        
        layeredPane = getLayeredPane();
        
        drawingPanel.setBackground(Color.DARK_GRAY);
        drawingPanel.setBounds(0,HEIGHT_TOP_PANEL,DrawingPanel.WIDTH, DrawingPanel.HEIGHT-HEIGHT_TOP_PANEL);
        topPanel.setBounds(0,0,DrawingPanel.WIDTH, HEIGHT_TOP_PANEL);
        windowInteraction.setBounds(DrawingPanel.WIDTH/4, DrawingPanel.HEIGHT/3, 600,250);
        
        homepage.setBounds(0, 0, DrawingPanel.WIDTH, DrawingPanel.HEIGHT);
        
        layeredPane.add(homepage, JLayeredPane.DEFAULT_LAYER);


        addKeyListener(keyboardEvents);

        this.setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrix matrix, Player player) {        
        drawingPanel.setMatrix(matrix);
        drawingPanel.setPlayer(player);
    }

    //Metodo per sincronizzare il rendering tra i diversi Thread
    public static boolean isRendering() {
        return DrawingPanel.isRendering();
    }

    public void updateTopPanelFuel(int fuel, int fuelMax) {
        this.topPanel.updateFuel(fuel, fuelMax);
    }

    public void updateTopPanelHardness(int hardness, int hardnessMax) {
        this.topPanel.updateHardness(hardness, hardnessMax);
    }

    public void updateTopPanelInventory(int stones, int coins, int diamonds) {
        this.topPanel.updateInventory(stones, coins, diamonds);
    }

    public void setTexturePack(int id) {
        drawingPanel.setTexturesPack(id);
    }

    public void setVisibleDrawingPanel() {
        layeredPane.remove(homepage);
        homepage.setVisible(false);
        layeredPane.add(topPanel, 2);
        layeredPane.add(drawingPanel, 0);

        topPanel.refreshUI(gameplay.getPlayer(), gameplay.getInventory());

        //Porto il focus sulla schermata del gioco
        requestFocusInWindow();

        updateGUI(gameplay.getMatrix(), gameplay.getPlayer());
    }

    public void setVisibleHomepage(Gameplay gameplay) {
        layeredPane.remove(drawingPanel);
        layeredPane.remove(topPanel);

        layeredPane.add(homepage, 0);
        homepage.setVisibleOptionsESC(gameplay);
        homepage.setVisible(true);
    }

    public void setVisibileWindowInteraction(Gameplay gameplay, String nameStructure) {
        inOptions = true;
        layeredPane.add(windowInteraction,1);
        layeredPane.remove(drawingPanel);

        windowInteraction.setVisibleWindow(gameplay, nameStructure);
    }
    
    public void errorMessage(String errorMessage) {
        inOptions = true;
        layeredPane.remove(drawingPanel);
        layeredPane.remove(homepage);
        layeredPane.add(windowInteraction,1);
        homepage.stopAudioMusic();
        
        windowInteraction.error(errorMessage);
    }
    
    public void escapeVisibleWindowInteraction(){
        layeredPane.remove(windowInteraction);
        inOptions = false;
        
        gameplay.playGame();
        
        topPanel.refreshUI(gameplay.getPlayer(), gameplay.getInventory());
        
        //Porto il focus sulla schermata del gioco
        requestFocusInWindow();
        updateGUI(gameplay.getMatrix(), gameplay.getPlayer());
        layeredPane.add(drawingPanel);
    }
    
    public void setUpgradeCost(Gameplay gameplay){
        windowInteraction.setUpgrade(gameplay);
    }

}//end class
