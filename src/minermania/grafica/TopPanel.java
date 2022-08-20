package minermania.grafica;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class TopPanel extends JPanel {

    private JProgressBar durezza = new JProgressBar(0, 100);
    private JProgressBar carburante = new JProgressBar(0, 100);

    private final String PIETRE = "Pietre: ";
    private final String MONETE = "Monete: ";
    private final String DIAMANTI = "Diamanti: ";
    
    private static final int ICONHEIGHTWIDHT = 30;

    private JLabel iconaPietre = new JLabel(getImageIcon("./src/minermania/grafica/texture/icone/stone.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel iconaMonete = new JLabel(getImageIcon("./src/minermania/grafica/texture/icone/wallet.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel iconaDiamanti = new JLabel(getImageIcon("./src/minermania/grafica/texture/icone/diamante.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    
    private JLabel pietre = new JLabel("0");
    private JLabel monete = new JLabel("0");
    private JLabel diamanti = new JLabel("0");
    
    public TopPanel() {
        
        add(durezza);
        add(carburante);
        add(iconaPietre);
        add(pietre);
        add(iconaMonete);
        add(monete);
        add(iconaDiamanti);
        add(diamanti);
        setUIProgressBar();
    }

    public void updateCarburante(int carburante, int carburanteMax) {
        this.carburante.setMaximum(carburanteMax);
        this.carburante.setValue(carburante);
    }

    public void updateDurezza(int durezza, int durezzaMax) {
        this.durezza.setMaximum(durezzaMax);
        this.durezza.setValue(durezza);
        if (durezzaMax != 0) {
            this.durezza.setString("Durezza: " + (durezza * 100 / durezzaMax));
        }
    }

    public void updateInventario(int pietre, int monete, int diamanti) {
        this.pietre.setText(PIETRE + pietre);
        this.monete.setText(MONETE + monete);
        this.diamanti.setText(DIAMANTI + diamanti);
    }

    private void setUIProgressBar() {
        durezza.setStringPainted(true);
        durezza.setBackground(Color.RED);
        durezza.setForeground(Color.GREEN);

        carburante.setString("Carburante");
        carburante.setStringPainted(true);
        carburante.setForeground(Color.ORANGE);

        BasicProgressBarUI uiCarborante = new BasicProgressBarUI() {
            protected Color getSelectionBackground() {
                // string color over the background "return Color.green;" 
                return Color.BLACK;
            }

            protected Color getSelectionForeground() {
                return Color.BLACK; // string color over the foreground
            }
        };
        carburante.setUI(uiCarborante);

        BasicProgressBarUI uiDurezza = new BasicProgressBarUI() {
            protected Color getSelectionBackground() {
                // string color over the background "return Color.green;" 
                return Color.BLACK;
            }

            protected Color getSelectionForeground() {
                return Color.BLACK; // string color over the foreground
            }
        };
        durezza.setStringPainted(true);
        durezza.setString("Durezza: 0");
        durezza.setUI(uiDurezza);
    }
    
    private ImageIcon getImageIcon(String path, int width, int height){
        BufferedImage bImage = new BufferedImage(width, height, BufferedImage.TRANSLUCENT);
        try {
            bImage = DrawingPanel.resizeImage(ImageIO.read(new File(path)), width, height);
        } catch (IOException ex) {}
        return new ImageIcon(bImage);
    }

}
