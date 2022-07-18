package minermania.eventi;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.SwingWorker;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.grafica.DrawingPanel;
import minermania.grafica.MainGUI;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class EventoTastiera implements KeyListener {

    private Matrice matrice;
    private MainGUI gui;
    public static final int STEP = 1;
    private Giocatore giocatore;

    public EventoTastiera(Matrice matrice, MainGUI gui, Giocatore giocatore) {
        this.matrice = matrice;
        this.gui = gui;
        this.giocatore = giocatore;

    }//End constructor

    public void keyPressed(KeyEvent e) {

    }//End method keyPressed()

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

    public void keyTyped(KeyEvent e) {

    }//End method keyTyped()

    private void executeMethodInBackground(KeyEvent e) {
        SwingWorker worker = new SwingWorker<Void, Void>() {

            @Override
            public Void doInBackground() {

                int elementoRiga = giocatore.getY(); //Numero della riga dell'elemento sulla matrice
                int elementoColonna = giocatore.getX(); //Numero della colonna dell'elemento sulla matrice

                int matriceX = matrice.getX();
                int matriceY = matrice.getY();
                
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_D:
                        //Controllo necessario per gestire gli estremi
                        //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                        if (matriceX < matrice.COLUMNS - (OggettoPosizionabile.TEXTUREHEIGHTWIDHT / 2)) {
                            matriceX = matriceX + STEP;
                            elementoColonna = elementoColonna + STEP;
                        }
                        break;
                        
                    case KeyEvent.VK_A:
                        if (matriceX > (-OggettoPosizionabile.TEXTUREHEIGHTWIDHT / 2)) {
                            matriceX = matriceX - STEP;
                            elementoColonna = elementoColonna - STEP;
                        }
                        break;
                        
                    case KeyEvent.VK_W: //Da sistemare
                        elementoRiga = elementoRiga - STEP;
                        matriceY = matriceY - STEP;
                        break;
                        
                    case KeyEvent.VK_S:
                        if (matriceY < matrice.ROWS - (DrawingPanel.HEIGHT / OggettoPosizionabile.TEXTUREHEIGHTWIDHT) / 2) {
                            matriceY = matriceY + STEP;
                            elementoRiga = elementoRiga + STEP;
                        }
                        break;
                }

                //Ricavo l'elemento che sto colpendo
                OggettoPosizionabile elemento = matrice.getOggettoPosizionabile(elementoRiga, elementoColonna);
                //Colpisco e controllo se è un blocco vuoto
                if (matrice.hitElemento(elemento, giocatore)) {
                    //Sposto la matrice
                    matrice.setXY(matriceX, matriceY);
                    //Sposto il giocatore in modo tale che rimane sempre al centro
                    giocatore.setXY(elementoColonna, elementoRiga);
                }
                return null;
            }

            @Override
            public void done() {
                gui.updateGUI(matrice);
            }

        };
        worker.execute();
    }//End method executeMethodInBackground()

    private void moveMatrix(KeyEvent e) {
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();

        //Da sistemare l'estremo superiore
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                if (matriceX < matrice.COLUMNS - (OggettoPosizionabile.TEXTUREHEIGHTWIDHT / 2)) {
                    matrice.setXY(matriceX + STEP, matriceY);
                }
                break;
            case KeyEvent.VK_A:
                if (matriceX > (-OggettoPosizionabile.TEXTUREHEIGHTWIDHT / 2)) {
                    matrice.setXY(matriceX - STEP, matriceY);
                }
                break;
            case KeyEvent.VK_W: //Da sistemare
                matrice.setXY(matriceX, matriceY - STEP);
                break;
            case KeyEvent.VK_S:
                if (matriceY < matrice.ROWS - (DrawingPanel.HEIGHT / OggettoPosizionabile.TEXTUREHEIGHTWIDHT) / 2) {
                    matrice.setXY(matriceX, matriceY + STEP);
                }
                break;
        }

    }//End method moveMatrix()

}
