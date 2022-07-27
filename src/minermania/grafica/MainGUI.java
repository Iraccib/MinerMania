package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.Gameplay;
import minermania.eventi.EventoTastiera;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import minermania.json.ReadJSON;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
    EventoTastiera tastiera;

    //Costruttore inizializza la GUI
    public MainGUI(Matrice matrice, Giocatore giocatore, Inventario inventario) {
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contPane = getContentPane();
        contPane.setLayout(new BoxLayout(contPane, 1)); //Bisogna decidere il layout

        drawingPanel.setBackground(Color.DARK_GRAY); //In background ci mettiamo l'immagine dello sfondo?
        drawingPanel.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));

        contPane.add(topPanel);
        contPane.add(drawingPanel);

        Gameplay gameplay = new Gameplay(matrice, giocatore, inventario, this);
        addKeyListener(new EventoTastiera(gameplay));

        pack();

        setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrice matrice, Giocatore giocatore) {
        drawingPanel.setMatrice(matrice);
        drawingPanel.setGiocatore(giocatore);
        drawingPanel.repaint();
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

}//end class
