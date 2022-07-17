package minermania.eventi;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.logging.Level;
import java.util.logging.Logger;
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
        
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();
        
        //Da sistemare gli estremi della matrice
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                matrice.setXY(matriceX+STEP, matriceY);
                break;
            case KeyEvent.VK_A:
                matrice.setXY(matriceX-STEP, matriceY);
                break;
            case KeyEvent.VK_W:
                matrice.setXY(matriceX, matriceY-STEP);
                break;
            case KeyEvent.VK_S:
                matrice.setXY(matriceX, matriceY+STEP);
                break;
            case KeyEvent.VK_E:
                System.out.println("Hai premuto il tasto E"); //Da sistemare
                break;
            case KeyEvent.VK_ESCAPE:
                System.out.println("Hai premuto il tasto ESC"); //Da sistemare
                break;
        }
        gui.updateGUI(matrice);
        try {
            Thread.sleep(500);
        } catch (InterruptedException ex) {
            Logger.getLogger(EventoTastiera.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void keyReleased(KeyEvent e) {
    }

    public void keyTyped(KeyEvent e) {
    }

}
