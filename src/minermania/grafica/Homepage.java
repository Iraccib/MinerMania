package minermania.grafica;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import static java.awt.event.KeyEvent.VK_CAPS_LOCK;
import static java.awt.event.KeyEvent.VK_ESCAPE;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.KeyStroke;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import minermania.Gameplay;
import minermania.eventi.EventoTastiera;
import minermania.eventi.PopUp;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import static minermania.grafica.DrawingPanel.resizeImage;
import minermania.json.ReadJSON;

public class Homepage extends JPanel implements ChangeListener {

    private int volume = 50;

    private JButton btnNewGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/newGame.png")));
    private JButton btnResumeGame = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/resume.png")));
    private JButton btnOptions = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/options.png")));
    private JButton btnQuit = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/quit.png")));
    private JButton btnQuitOptions = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/quit.png")));
    private JButton btnBack = new JButton(new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/back.png")));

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
    JPanel jpanelBack = new JPanel(new GridLayout(0, 2, 1, 1));

    public Homepage(Gameplay gameplay) {
        setAttributi(gameplay);

        setSfondo(1);

        settingsPulsante(btnNewGame);
        settingsPulsante(btnResumeGame);
        settingsPulsante(btnOptions);
        settingsPulsante(btnBack);
        settingsPulsante(btnQuit);
        settingsPulsante(btnQuitOptions);
        //back.setBorderPainted(false);

        btnNewGame.addActionListener(e -> newGameHandler());
        btnResumeGame.addActionListener(e -> resumeGameHandler());
        btnOptions.addActionListener(e -> impostazioniHandler());
        btnBack.addActionListener(e -> backHandler());
        btnQuit.addActionListener(e -> quitHandler());
        btnQuitOptions.addActionListener(e -> quitHandler());

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jpanelButton.add(btnNewGame);
        jpanelButton.add(btnResumeGame);
        jpanelButton.add(btnOptions);
        jpanelButton.add(btnQuit);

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

        btnBack.setPreferredSize(new Dimension(20, 20));
        jpanelBack.add(btnBack);
        jpanelBack.add(btnQuitOptions);

        jpanelImpostazioni.add(jpanelImmagineImpostazioni);
        jpanelImpostazioni.add(jpanelVolume);
        jpanelImpostazioni.add(jpanelBack);

        jpanel.add(jpanelImpostazioni);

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

            matrice.setXY((int) (Matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);

            //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
            giocatore.setXY(Matrice.COLUMNS / 2, -1);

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
        btnBack.grabFocus();
    }//end method impostazioniHandler()

    private void backHandler() {
        jpanelImpostazioni.setVisible(false);

        jpanelButton.setVisible(true);
        btnNewGame.grabFocus();
    }//end method backHandler()

    private void quitHandler() {
        System.exit(0);
    }//end method quitHandler()

    //Metodo richiamato quando si muove la JSliderBar
    @Override
    public void stateChanged(ChangeEvent e) {
        volume = sliderVolumeAudio.getValue();
        labelVolume.setText("Volume: " + volume);
    }//end method stateChanged()

}//end class
