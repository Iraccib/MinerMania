package minermania.graphics;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.plaf.basic.BasicProgressBarUI;
import minermania.Gameplay;
import static minermania.graphics.WindowInteraction.ICONSPATH;
import minermania.player.Inventory;
import minermania.player.Player;

public class TopPanel extends JPanel {

    //Attributi:
    private JProgressBar hardness = new JProgressBar(0, 100);
    private JProgressBar fuel = new JProgressBar(0, 100);

    private static final int ICONHEIGHTWIDHT = 30;

    private JLabel stonesIcon = new JLabel(getImageIcon(ICONSPATH + "stone.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel coinsIcon = new JLabel(getImageIcon(ICONSPATH + "coins.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));
    private JLabel diamondsIcon = new JLabel(getImageIcon(ICONSPATH + "diamond.png", ICONHEIGHTWIDHT, ICONHEIGHTWIDHT));

    private JLabel stonesJLabel = new JLabel("0");
    private JLabel coinsJLabel = new JLabel("0");
    private JLabel diamondsJLabel = new JLabel("0");
    private BufferedImage backgroundTopPanel;
    public static final Color BACKGROUND_COLOR = new Color(192, 192, 192);

    //Metodi:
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
    }//end constructor

    //Aggiorno il carburante sulla JProgressBar
    public void updateFuel(int fuel, int fuelMax) {
        this.fuel.setMaximum(fuelMax);
        this.fuel.setValue(fuel);
    }//end method updateFuel()

    //Aggiorno la durezza sulla JProgressBar
    public void updateHardness(int hardness, int hardnessMax) {
        this.hardness.setMaximum(hardnessMax);
        this.hardness.setValue(hardness);
        if (hardnessMax != 0) {
            this.hardness.setString("Durezza: " + (hardness * 100 / hardnessMax) + "%");
        }
    }//end method updateHardness()

    //Aggiorno l'inventario
    public void updateInventory(int stones, int coins, int diamonds) {
        this.stonesJLabel.setText(String.valueOf(stones));
        this.coinsJLabel.setText(String.valueOf(coins));
        this.diamondsJLabel.setText(String.valueOf(diamonds));
    }//end method updateInventory()

    //Modifico l'interfaccia visiva delle JProgressBar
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
    }//end method setUIProgressBar()

    //Restituisce un ImageIcon del path ricevuto, con le relative misure
    private ImageIcon getImageIcon(String path, int width, int height) {
        BufferedImage bImage = new BufferedImage(width, height, BufferedImage.OPAQUE);
        try {
            bImage = DrawingPanel.resizeImage(ImageIO.read(new File(path)), width, height);
        } catch (IOException ex) {
            new Gameplay().error("<html>Si è verificato un errore nella lettura delle icone.<br>Si prega di contattare gli sviluppatori.</html>");
        }
        return new ImageIcon(bImage);
    }//end method getImageIcon()

    //Come sfondo di TopPanel disegna un rettangolo di colore BACKGROUND_COLOR
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(BACKGROUND_COLOR);
        g.fillRect(0, 0, getWidth(), getHeight());
    }//end method paintComponent()

    //Metodo per aggiornare l'intera UI di TopPanel
    public void refreshUI(Player player, Inventory inventory) {
        updateFuel(player.getFuel(), player.getFuelMax());
        updateInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
        updateHardness(0, 100);
        repaint();
    }//end method refreshUI()
}//end class
