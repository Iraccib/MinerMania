package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.eventi.EventoTastiera;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;

public class MainGUI extends JFrame {

    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel();
    private TopPanel topPanel = new TopPanel();
   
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
        
        EventoTastiera tasto = new EventoTastiera(matrice, this, giocatore, inventario);
        addKeyListener(tasto);

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrice.setXY( (int)(matrice.COLUMNS - ELEMENTSONSCREEN) / 2,-(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        giocatore.setXY(matrice.COLUMNS / 2,-1);
        pack();

        setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrice matrice, Giocatore giocatore) {
        drawingPanel.setMatrice(matrice);
        drawingPanel.setGiocatore(giocatore);
        drawingPanel.repaint();
    }
    
    public void updateTopPanel(int carburanteMax, int carburante, int durezza, int durezzaMax, int pietre, int monete, int diamanti){
        this.topPanel.update(carburanteMax, carburante, durezza, durezzaMax, pietre, monete, diamanti);
    }

}//end class
