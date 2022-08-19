package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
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
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import minermania.Gameplay;
import minermania.eventi.EventoTastiera;
import minermania.eventi.PopUp;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.grafica.DrawingPanel.HEIGHT;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import static minermania.grafica.DrawingPanel.WIDTH;
import static minermania.grafica.DrawingPanel.resizeImage;
import minermania.json.ReadJSON;
import minermania.oggettiPosizionabili.elementi.*;

public class Homepage extends JPanel implements ChangeListener {

    private int volume = 50;

    private JButton newGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/newGame.png")));
    private JButton resumeGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/resume.png")));
    private JButton impostazioni = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/options.png")));
    private JButton back = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/stone.png")));

    private Inventario inventario;
    private Matrice matrice;
    private Giocatore giocatore;
    private Gameplay gameplay;

    private static BufferedImage textureSfondo;

    private JSlider sliderVolumeAudio = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);
    private JLabel labelVolume = new JLabel("Volume : " + volume);

    JPanel jpanel = new JPanel();

    JPanel jpanelButton = new JPanel(new GridLayout(0, 1, 20, 10));
    JPanel jpanelImpostazioni = new JPanel(new GridLayout(0, 1, 20, 1));
    JPanel jpanelImmagineImpostazioni = new JPanel(new GridLayout(0, 1, 1, 1));
    JPanel jpanelVolume = new JPanel(new GridLayout(1, 0, 1, 1));
    JPanel jpanelBack = new JPanel(new GridLayout(0, 1, 1, 1));

    public Homepage(Gameplay gameplay) {
        setAttributi(gameplay);

        setSfondo(1);

        settingsPulsante(newGame);
        settingsPulsante(resumeGame);
        settingsPulsante(impostazioni);
        settingsPulsante(back);
        //back.setBorderPainted(false);

        newGame.addActionListener(e -> newGameHandler());
        resumeGame.addActionListener(e -> resumeGameHandler());
        impostazioni.addActionListener(e -> impostazioniHandler());
        back.addActionListener(e -> backHandler());

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jpanelButton.add(newGame);
        jpanelButton.add(resumeGame);
        jpanelButton.add(impostazioni);

        jpanel.add(jpanelButton);
        add(jpanel);

        settingsImpostazioni();
    }//end constructor
    
    private void setAttributi(Gameplay gameplay) {
        matrice = gameplay.getMatrice();
        inventario = gameplay.getInventario();
        giocatore = gameplay.getGiocatore();
        this.gameplay = gameplay;
    }//end method setAttributi()

    //Rimuove tutte le parti decorative del pulsante
    private void settingsPulsante(JButton button) {
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        //button.setBorderPainted(false);

        //Fa si che il focus dei tasti non vada sui bottoni
        button.setFocusable(false);
    }//end method settingsPulsante()

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(textureSfondo, 0, 0, null);
    }//end method paintComponent()

    public void setSfondo(int sfondoID) {
        String sfondo_texturePath = "./src/minermania/grafica/texture/sfondo/sfondo" + 1 + ".png";
        try { //Gestione delle img_templateTasti
            textureSfondo = resizeImage(ImageIO.read(new File(sfondo_texturePath)), 1060, 960);
        } catch (IOException e) {
        }
    }//end method setSfondo()

    private void settingsImpostazioni() {
        String img_templateTasti = "./src/minermania/grafica/texture/sfondo/template_opzioni.png";
        JLabel picLabel;
        try {
            //Inserisco l'immagine nella JLabel
            picLabel = new JLabel(new ImageIcon(resizeImage(ImageIO.read(new File(img_templateTasti)), 320, 140)));
            jpanelImmagineImpostazioni.add(picLabel);

            picLabel.setBorder(BorderFactory.createEmptyBorder());

        } catch (IOException ex) {
            Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }

        //Impostazioni dello slider
        sliderVolumeAudio.addChangeListener(this);
        sliderVolumeAudio.setMajorTickSpacing(25);
        sliderVolumeAudio.setPaintLabels(true);
        sliderVolumeAudio.setPaintTicks(true);

        //Selezione font-text
        sliderVolumeAudio.setFont(new Font("Serif", Font.ITALIC, 20));
        labelVolume.setFont(new Font("Serif", Font.ITALIC, 20));

        labelVolume.setBorder(BorderFactory.createEmptyBorder());
        sliderVolumeAudio.setBorder(BorderFactory.createEmptyBorder());

        jpanelVolume.add(labelVolume);
        jpanelVolume.add(sliderVolumeAudio);

        back.setPreferredSize(new Dimension(20, 20));
        jpanelBack.add(back);

        jpanelImpostazioni.add(jpanelImmagineImpostazioni);
        jpanelImpostazioni.add(jpanelVolume);
        jpanelImpostazioni.add(jpanelBack);

        jpanel.add(jpanelImpostazioni);

        jpanelImpostazioni.setVisible(false);
        jpanelImpostazioni.setVisible(false);
        jpanelImpostazioni.setVisible(false);
    }//end method settingsImpostazioni()

    private void newGameHandler() {
        jpanel.remove(jpanelButton);
        jpanel.setVisible(false);
        //Avvio la schermata del gioco
        gameplay.setVisible();
    }//end method newGameHandler()

    private void resumeGameHandler() {
        PopUp popUp = new PopUp();
        ReadJSON readJSON = new ReadJSON();

        if (!readJSON.readFile()) {
            popUp.showPopUpErrorMessage("Salvataggio non presente o corrotto", "Errore", popUp.setIconPopUp("noFind.png"));
        } else {
            matrice = readJSON.getMatrice();
            giocatore = readJSON.getGiocatore();
            inventario = readJSON.getInventario();

            matrice.setXY((int) (matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);

            //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
            giocatore.setXY(matrice.COLUMNS / 2, -1);

            gameplay.setMatrice(matrice);
            gameplay.setGiocatore(giocatore);
            gameplay.setInventario(inventario);

            gameplay.refreshGUI(matrice, giocatore);
        }
        jpanel.remove(jpanelButton);
        jpanel.setVisible(false);
        gameplay.setVisible();
    }//end method resumeGameHandler()

    private void impostazioniHandler() {
        jpanelButton.setVisible(false);

        jpanelImpostazioni.setVisible(true);
        jpanelImpostazioni.setVisible(true);
        jpanelImpostazioni.setVisible(true);
    }//end method impostazioniHandler()
    
    private void backHandler() {
        jpanelImpostazioni.setVisible(false);
        jpanelImpostazioni.setVisible(false);
        jpanelImpostazioni.setVisible(false);

        jpanelButton.setVisible(true);
    }//end method backHandler()
    
    //Metodo richiamato quando si muove la JSliderBar
    @Override
    public void stateChanged(ChangeEvent e) {
        volume = sliderVolumeAudio.getValue();
        labelVolume.setText("Volume: " + volume);
    }//end method stateChanged()
}//end class
