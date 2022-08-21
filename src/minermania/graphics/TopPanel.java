package minermania.graphics;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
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
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.basic.BasicProgressBarUI;
import static minermania.graphics.DrawingPanel.HEIGHT;
import static minermania.graphics.DrawingPanel.WIDTH;
import static minermania.graphics.DrawingPanel.resizeImage;

public class TopPanel extends JPanel {

    private JProgressBar hardness = new JProgressBar(0, 100);
    private JProgressBar fuel = new JProgressBar(0, 100);

    private static final int ICONHEIGHTWIDHT = 30;

    private JLabel stonesIcon = new JLabel(getImageIcon("./src/minermania/graphics/textures/icons/stone.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel coinsIcon = new JLabel(getImageIcon("./src/minermania/graphics/textures/icons/coins.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel diamondsIcon = new JLabel(getImageIcon("./src/minermania/graphics/textures/icons/diamond.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));

    private JLabel stonesJLabel = new JLabel("0");
    private JLabel coinsJLabel = new JLabel("0");
    private JLabel diamondsJLabel = new JLabel("0");
    private BufferedImage backgroundTopPanel;

    public TopPanel() {
        add(hardness);
        add(fuel);
        add(stonesIcon);
        add(stonesJLabel);
        add(coinsIcon);
        add(coinsJLabel);
        add(diamondsIcon);
        add(diamondsJLabel);
        setUIProgressBar();
    }

    public void updateCarburante(int carburante, int carburanteMax) {
        this.fuel.setMaximum(carburanteMax);
        this.fuel.setValue(carburante);
    }

    public void updateDurezza(int durezza, int durezzaMax) {
        this.hardness.setMaximum(durezzaMax);
        this.hardness.setValue(durezza);
        if (durezzaMax != 0) {
            this.hardness.setString("Durezza: " + (durezza * 100 / durezzaMax) + "%");
        }
    }

    public void updateInventario(int stones, int coins, int diamonds) {
        this.stonesJLabel.setText(String.valueOf(stones));
        this.coinsJLabel.setText(String.valueOf(coins));
        this.diamondsJLabel.setText(String.valueOf(diamonds));
    }

    private void setUIProgressBar() {
        hardness.setStringPainted(true);
        hardness.setBackground(Color.RED);
        hardness.setForeground(Color.GREEN);

        fuel.setString("Carburante");
        fuel.setStringPainted(true);
        fuel.setForeground(Color.ORANGE);

        BasicProgressBarUI uiFuel = new BasicProgressBarUI() {
            protected Color getSelectionBackground() {
                // string color over the background "return Color.green;" 
                return Color.BLACK;
            }

            protected Color getSelectionForeground() {
                return Color.BLACK; // string color over the foreground
            }
        };
        fuel.setUI(uiFuel);

        BasicProgressBarUI uiHardness = new BasicProgressBarUI() {
            protected Color getSelectionBackground() {
                // string color over the background "return Color.green;" 
                return Color.BLACK;
            }

            protected Color getSelectionForeground() {
                return Color.BLACK; // string color over the foreground
            }
        };
        hardness.setStringPainted(true);
        hardness.setString("Durezza: 0");
        hardness.setUI(uiHardness);
    }

    private ImageIcon getImageIcon(String path, int width, int height) {
        BufferedImage bImage = new BufferedImage(width, height, BufferedImage.OPAQUE);
        try {
            bImage = DrawingPanel.resizeImage(ImageIO.read(new File(path)), width, height);
        } catch (IOException ex) {
        }
        return new ImageIcon(bImage);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(255, 255, 255));
        g.fillRect(0, 0, 1060, 44);
    }//end method paintComponent()

    public void resetUI() {
        repaint();
    }

}//end class
