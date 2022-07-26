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

        addKeyListener(new EventoTastiera(matrice, this, giocatore, inventario));

        pack();

        setVisible(true);
    }// end constructor

    //Metodo per aggiornare la GUI
    public void updateGUI(Matrice matrice, int matriceX, int matriceY, Giocatore giocatore) {
        drawingPanel.setMatrice(matrice, matriceX, matriceY);
        drawingPanel.setGiocatore(giocatore);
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

    //Metodo per resettare il gioco (solo) quando si finisce il carburante
    public void resetGame(Giocatore giocatore, Inventario inventario, Matrice matrice, EventoTastiera tastiera) {
        ReadJSON readJSON = new ReadJSON();
        //Leggo i valori di default
        readJSON.readDefaultValue();
        giocatore = readJSON.getGiocatore();
        inventario = readJSON.getInventario();
        //Creo una nuova matrice
        matrice.createMatrix();
        //Passo i nuovi attributi alla classe EventoTastiera
        tastiera.setAttributi(matrice, inventario, giocatore);
        //Centratura
        matrice.setXY((int) (matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        giocatore.setXY(matrice.COLUMNS / 2, -1);
        //Aggiorno la GUI
        updateGUI(matrice, matrice.getX(), matrice.getY(), giocatore);
    }

}//end class
