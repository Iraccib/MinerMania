package minermania.eventi;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.SwingWorker;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.grafica.DrawingPanel;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import minermania.grafica.MainGUI;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;

public class EventoTastiera implements KeyListener {

    private Matrice matrice;
    private MainGUI gui;
    private Giocatore giocatore;
    private Inventario inventario;
    public static final int STEP = 1;
    private int elementoRiga;
    private int elementoColonna;
    private int matriceX;
    private int matriceY;

    public EventoTastiera(Matrice matrice, MainGUI gui, Giocatore giocatore, Inventario inventario) {
        this.matrice = matrice;
        this.gui = gui;
        this.giocatore = giocatore;
        this.inventario = inventario;
    }//End constructor

    @Override
    public void keyPressed(KeyEvent e) {

    }//End method keyPressed()

    @Override
    public void keyReleased(KeyEvent e) {

        //Se eseguo tasti diversi da E ed ESC allora ho un interazione con la matrice
        if ((e.getKeyCode() != KeyEvent.VK_E) && (e.getKeyCode() != KeyEvent.VK_ESCAPE)) {
            executeMethodInBackground(e);
        } else {
            //Debugging
            switch (e.getKeyCode()) {
                case KeyEvent.VK_E:
                    System.out.println("Hai premuto il tasto E"); //Da sistemare
                    break;
                case KeyEvent.VK_ESCAPE:
                    System.out.println("Hai premuto il tasto ESC"); //Da sistemare
                    break;
            }
        }
    }//End method keyReleased()

    @Override
    public void keyTyped(KeyEvent e) {

    }//End method keyTyped()

    private void executeMethodInBackground(KeyEvent e) {
        SwingWorker worker = new SwingWorker<Void, Void>() {

            @Override
            public Void doInBackground() {

                elementoRiga = giocatore.getY(); //Numero della riga dell'elemento sulla matrice
                elementoColonna = giocatore.getX(); //Numero della colonna dell'elemento sulla matrice
                matriceX = matrice.getX();
                matriceY = matrice.getY();

                controlloKeyTastiera(e);

                //Ricavo l'elemento che sto colpendo
                OggettoPosizionabile elemento = matrice.getOggettoPosizionabile(elementoRiga, elementoColonna);
                //Colpisco e controllo se è un blocco vuoto
                if (matrice.hitElemento(elemento, giocatore, inventario)) {
                    //Sposto la matrice
                    matrice.setXY(matriceX, matriceY);
                    //Sposto il giocatore in modo tale che rimane sempre al centro
                    giocatore.setXY(elementoColonna, elementoRiga);
                }
                gui.updateTopPanel(100, giocatore.getCarburante(), elemento.getDurezza(), elemento.getDurezzaMax(), inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
                return null;
            }

            @Override
            public void done() {
                gui.updateGUI(matrice, giocatore);
            }

        };
        worker.execute();
    }//End method executeMethodInBackground()

    private void controlloKeyTastiera(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                //Controllo necessario per gestire gli estremi
                //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                if (matriceX < (matrice.COLUMNS -1) - (ELEMENTSONSCREEN / 2)) {
                    matriceX = matriceX + STEP;
                    elementoColonna = elementoColonna + STEP;
                }
                break;

            case KeyEvent.VK_A:
                if (matriceX > (-ELEMENTSONSCREEN / 2)) {
                    matriceX = matriceX - STEP;
                    elementoColonna = elementoColonna - STEP;
                }
                break;

            case KeyEvent.VK_W: //Da sistemare
                elementoRiga = elementoRiga - STEP;
                matriceY = matriceY - STEP;
                break;

            case KeyEvent.VK_S:
                if (matriceY < matrice.ROWS - (DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    matriceY = matriceY + STEP;
                    elementoRiga = elementoRiga + STEP;
                }
                break;
        }
    }//End method controlloKeyTastiera()

}//End class
