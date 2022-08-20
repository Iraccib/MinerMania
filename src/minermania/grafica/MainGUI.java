package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.Gameplay;
import minermania.eventi.EventoTastiera;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
    private Homepage homepage;
    private EventoTastiera tastiera;
    private Container contPane;
    private Gameplay gameplay;
    
    //Costruttore inizializza la GUI
    public MainGUI(Matrice matrice, Giocatore giocatore, Inventario inventario) {
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        contPane = getContentPane();
        contPane.setLayout(new BoxLayout(contPane, 1)); //Bisogna decidere il layout

        gameplay = new Gameplay(matrice, giocatore, inventario, this);
        
        homepage = new Homepage(gameplay);
        homepage.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        contPane.add(homepage);
        
        pack();

        setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrice matrice,Giocatore giocatore) {
        drawingPanel.setMatrice(matrice);
        drawingPanel.setGiocatore(giocatore);
    }
    
    //Metodo per sincronizzare il rendering tra i diversi Thread
    public static boolean isRendering(){
        return DrawingPanel.isRendering();
    }

    public void updateTopPanelCarburante(int carburante, int carburanteMax) {
        this.topPanel.updateCarburante(carburante, carburanteMax);
    }

    public void updateTopPanelDurezza(int durezza, int durezzaMax) {
        this.topPanel.updateDurezza(durezza, durezzaMax);
    }

    public void updateTopPanelInventario(int pietre, int monete, int diamanti) {
        this.topPanel.updateInventario(pietre, monete, diamanti);
    }

    public void setTexturePack(int id) {
        drawingPanel.setTexturePack(id);
    }
    
    public void setVisibleGame(){
        contPane.remove(homepage);
        
        drawingPanel.setBackground(Color.DARK_GRAY);
        drawingPanel.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        contPane.add(topPanel);
        contPane.add(drawingPanel);
        
        //Porto il focus sulla schermata del gioco
        requestFocusInWindow();
        tastiera = new EventoTastiera(gameplay);
        addKeyListener(tastiera);
    }
    
    //Ripristino i parametri contenuti nella classe EventoTastiera.java
    public void resetParameter(){
        tastiera.setAttributi();
    }

}//end class
