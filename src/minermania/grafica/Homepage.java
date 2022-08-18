package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import static java.awt.Transparency.TRANSLUCENT;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import minermania.eventi.EventoTastiera;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import static minermania.grafica.DrawingPanel.HEIGHT;
import static minermania.grafica.DrawingPanel.WIDTH;
import static minermania.grafica.DrawingPanel.resizeImage;
import minermania.oggettiPosizionabili.elementi.*;

public class Homepage extends JPanel {

    private JButton newGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/newGame2.png")));
    private JButton resumeGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/resume3.png")));
    private JButton impostazioni = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/options2.png")));

    private static BufferedImage textureSfondo;

    JPanel jpanel = new JPanel();
    
    JPanel jpanelButton = new JPanel(new GridLayout(0, 1, 20, 10));
    

    public Homepage() {
        repaint();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;
        setSfondo(4);
        renderSfondo(g2d);
    }//end paint()

    public void setSfondo(int sfondoID) {

        String sfondo_texturePath = "./src/minermania/grafica/texture/sfondo/sfondo" + 1 + ".png";
        try { //Gestione delle texture
            textureSfondo = resizeImage(ImageIO.read(new File(sfondo_texturePath)), 1060, 960);
        } catch (IOException e) {
        }
    }//end method setSfondo()

    private void renderSfondo(Graphics2D g2d) {
        g2d.drawImage(textureSfondo, 0, 0, null);
        renderButton();
    }

    private void renderButton() {

        newGame.setOpaque(false);
        newGame.setContentAreaFilled(false);
        newGame.setBorderPainted(false);

        resumeGame.setOpaque(false);
        resumeGame.setContentAreaFilled(false);
        resumeGame.setBorderPainted(false);

        impostazioni.setOpaque(false);
        impostazioni.setContentAreaFilled(false);
        impostazioni.setBorderPainted(false);
        

        jpanelButton.add(newGame);

        jpanelButton.add(resumeGame);
        jpanelButton.add(impostazioni);

        jpanel.add(jpanelButton, BorderLayout.CENTER);
        add(jpanel);
    }

}
