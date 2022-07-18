package minermania.eventi;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.SwingWorker;
import minermania.gestioneMatrice.Matrice;
import minermania.grafica.MainGUI;

public class EventoTastiera implements KeyListener {

    private Matrice matrice;
    private MainGUI gui;
    public static final int STEP = 1;

    public EventoTastiera(Matrice matrice, MainGUI gui) {
        this.matrice = matrice;
        this.gui = gui;

    }

    public void keyPressed(KeyEvent e) {

    }

    public void keyReleased(KeyEvent e) {

        executeMethodInBackground(e);
        /*
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();

        //Da sistemare gli estremi della matrice
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                matrice.setXY(matriceX + STEP, matriceY);
                break;
            case KeyEvent.VK_A:
                matrice.setXY(matriceX - STEP, matriceY);
                break;
            case KeyEvent.VK_W:
                matrice.setXY(matriceX, matriceY - STEP);
                break;
            case KeyEvent.VK_S:
                matrice.setXY(matriceX, matriceY + STEP);
                break;
            case KeyEvent.VK_E:
                System.out.println("Hai premuto il tasto E"); //Da sistemare
                break;
            case KeyEvent.VK_ESCAPE:
                System.out.println("Hai premuto il tasto ESC"); //Da sistemare
                break;
        }
        gui.updateGUI(matrice);
        */
    }

    public void keyTyped(KeyEvent e) {

    }

    private void executeMethodInBackground(KeyEvent e) {
        SwingWorker worker = new SwingWorker<Void, Void>() {

            @Override
            public Void doInBackground() {
                int matriceX = matrice.getX();
                int matriceY = matrice.getY();

                //Da sistemare gli estremi della matrice
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_D:
                        matrice.setXY(matriceX + STEP, matriceY);
                        break;
                    case KeyEvent.VK_A:
                        matrice.setXY(matriceX - STEP, matriceY);
                        break;
                    case KeyEvent.VK_W:
                        matrice.setXY(matriceX, matriceY - STEP);
                        break;
                    case KeyEvent.VK_S:
                        matrice.setXY(matriceX, matriceY + STEP);
                        break;
                    case KeyEvent.VK_E:
                        System.out.println("Hai premuto il tasto E"); //Da sistemare
                        break;
                    case KeyEvent.VK_ESCAPE:
                        System.out.println("Hai premuto il tasto ESC"); //Da sistemare
                        break;
                }
                
                gui.updateGUI(matrice);
                return null;
            }

            @Override
            public void done() {
                
            }
        };
        worker.execute();
    }

}
