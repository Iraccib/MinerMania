package minermania.graphics;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import minermania.Gameplay;
import minermania.events.PopUp;
import static minermania.graphics.DrawingPanel.resizeImage;
import minermania.player.GameMode;
import minermania.sounds.ThreadAudio;

public class Homepage extends JPanel implements ChangeListener {

    private static int volumeMusic = 4;
    private static int volumeEffects = 4;
    public static boolean inOptions = true;
    public static final int MINIMUM_VOLUME = -40;
    public static final int MAXIMUM_VOLUME = 6;
    public static boolean fastMode = false;

    private JButton btnNewGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/newGame.png"));
    private JButton btnFastMode = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/fastMode_Off.png"));
    private JButton btnResumeGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/resume.png"));
    private JButton btnOptions = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/options.png"));
    private JButton btnQuit = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/quit.png"));
    private JButton btnQuitOptions = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/quit.png"));
    private JButton btnBack = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/back.png"));

    private JButton btnSaveGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/save.png"));
    private JButton btnPlay = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/play.png"));

    private Gameplay gameplay;
    private GameMode gamemode;

    private static BufferedImage backgroundTexture;

    private ThreadAudio audioMusic = new ThreadAudio("./src/minermania/sounds/clip/soundtrack.wav", 45 * 1000);
    private JSlider sliderVolumeMusic = new JSlider(JSlider.HORIZONTAL, MINIMUM_VOLUME, MAXIMUM_VOLUME, volumeMusic);
    private JLabel lblVolumeMusic = new JLabel("Volume musica");

    private ThreadAudio audioEffects = new ThreadAudio("./src/minermania/sounds/clip/dirt.wav", 2 * 1000);
    private JSlider sliderVolumeEffects = new JSlider(JSlider.HORIZONTAL, MINIMUM_VOLUME, MAXIMUM_VOLUME, volumeEffects);
    private JLabel lblVolumeEffects = new JLabel("Volume effetti");

    private JPanel jpanel = new JPanel();

    private JPanel jPanelButton = new JPanel(new GridLayout(0, 1, 20, 10));
    private JPanel jPanelOptions = new JPanel(new GridLayout(0, 1, 20, 1));
    private JPanel jPanelOptionsImage = new JPanel(new GridLayout(0, 1, 1, 1));
    private JPanel jPanelVolume = new JPanel(new GridLayout(0, 2, 1, 1));
    private JPanel jPanelBack = new JPanel(new GridLayout(0, 2, 1, 1));

    MainGUI gui;

    public Homepage(Gameplay gameplay, MainGUI gui) {

        audioMusic.setAudio();
        audioMusic.audioLoop(volumeMusic);

        this.gameplay = gameplay;
        this.gui = gui;

        setBackgroundTexture(6);

        buttonSettings(btnNewGame);
        buttonSettings(btnFastMode);
        buttonSettings(btnResumeGame);
        buttonSettings(btnOptions);
        buttonSettings(btnBack);
        buttonSettings(btnQuit);
        buttonSettings(btnQuitOptions);
        //back.setBorderPainted(false);

        btnNewGame.addActionListener(e -> newGameHandler());
        btnFastMode.addActionListener(e -> fastModeHandler());
        btnResumeGame.addActionListener(e -> resumeGameHandler());
        btnOptions.addActionListener(e -> optionsHandler());
        btnBack.addActionListener(e -> backHandler());
        btnQuit.addActionListener(e -> quitHandler());
        btnQuitOptions.addActionListener(e -> quitHandler());
        btnPlay.addActionListener(e -> playHandler());
        btnSaveGame.addActionListener(e -> saveHandler());

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.add(btnNewGame);
        jPanelButton.add(btnFastMode);
        jPanelButton.add(btnResumeGame);
        jPanelButton.add(btnOptions);
        jPanelButton.add(btnQuit);

        jpanel.add(jPanelButton);
        add(jpanel);

        optionsAspect();

        jPanelSettings(jpanel);
        jPanelSettings(jPanelButton);
        jPanelSettings(jPanelOptions);

        //jpanel.setBackground(new Color(0,0,0,255));
        //jpanelImpostazioni.setBackground(new Color(0,0,0,255));
    }//end constructor

    //Rimuove tutte le parti decorative del pulsante
    private void buttonSettings(JButton button) {
        button.setOpaque(false);
        button.setContentAreaFilled(false);
    }//end method settingsPulsante()

    private void jPanelSettings(JPanel jpanel) {
        jpanel.setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundTexture, 0, 0, null);
    }//end method paintComponent()

    public void setBackgroundTexture(int sfondoID) {
        String backgroundTexturePath = "./src/minermania/graphics/textures/background/background" + sfondoID + ".png";
        try { //Gestione delle img_templateTasti
            backgroundTexture = resizeImage(ImageIO.read(new File(backgroundTexturePath)), 1060, 960);
        } catch (IOException e) {
            new PopUp().showPopUpException("Si è verificato un errore nella lettura delle texture di sfondo.\nSi prega di contattare gli sviluppatori");
        }
    }//end method setSfondo()

    //Rimuove tutte le parti decorative del pulsante
    private void jSliderSettings(JSlider slider) {
        slider.addChangeListener(this);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setBorder(BorderFactory.createEmptyBorder());
    }//end method settingsPulsante()

    private void optionsAspect() {
        String optionsTemplatePath = "./src/minermania/graphics/textures/background/optionsTemplate.png";
        JLabel optionsTemplateImage;
        try {
            //Inserisco l'immagine nella JLabel
            optionsTemplateImage = new JLabel(new ImageIcon(resizeImage(ImageIO.read(new File(optionsTemplatePath)), 320, 140)));
            jPanelOptionsImage.add(optionsTemplateImage);

            optionsTemplateImage.setBorder(BorderFactory.createEmptyBorder());

        } catch (IOException ex) {
            new PopUp().showPopUpException("Si è verificato un errore nella lettura delle texture delle opzioni.\nSi prega di contattare gli sviluppatori");
        }

        //Impostazioni dello slider
        jSliderSettings(sliderVolumeMusic);
        jSliderSettings(sliderVolumeEffects);

        //Selezione font-text
        lblVolumeMusic.setFont(new Font("Serif", Font.BOLD, 20));
        lblVolumeMusic.setBorder(BorderFactory.createEmptyBorder());
        lblVolumeEffects.setFont(new Font("Serif", Font.BOLD, 20));
        lblVolumeEffects.setBorder(BorderFactory.createEmptyBorder());

        jPanelVolume.add(lblVolumeMusic);
        jPanelVolume.add(sliderVolumeMusic);
        jPanelVolume.add(lblVolumeEffects);
        jPanelVolume.add(sliderVolumeEffects);

        btnBack.setPreferredSize(new Dimension(20, 20));
        jPanelBack.add(btnBack);
        jPanelBack.add(btnQuitOptions);

        jPanelOptions.add(jPanelOptionsImage);
        jPanelOptions.add(jPanelVolume);
        jPanelOptions.add(jPanelBack);

        jpanel.add(jPanelOptions);

        jPanelOptions.setVisible(false);
    }//end method settingsImpostazioni()

    private void newGameHandler() {
        gamemode = new GameMode(fastMode);
        jpanel.remove(jPanelButton);
        jpanel.setVisible(false);
        inOptions = false;
        gameplay.newGame();
        //Avvio la schermata del gioco
        gui.setVisibleDrawingPanel();
    }//end method newGameHandler()

    private void fastModeHandler() {
        fastMode = !fastMode;
        if (fastMode) {
            //disegno immagine Fast Mode: ON
            btnFastMode.setIcon(new ImageIcon("./src/minermania/graphics/textures/icons/fastMode_On.png"));
        } else {
            //disegno immagine Fast Mode: OFF
            btnFastMode.setIcon(new ImageIcon("./src/minermania/graphics/textures/icons/fastMode_Off.png"));
        }

    }//end method fastModeHandler()

    private void resumeGameHandler() {
        gamemode = new GameMode(fastMode);
        if (gameplay.resumeGame()) {
            jpanel.remove(jPanelButton);
            jpanel.setVisible(false);
            inOptions = false;
            gui.setVisibleDrawingPanel();
        }
    }

    private void optionsHandler() {
        jPanelButton.setVisible(false);

        //Apro il file e lo stream audio (ma non lo avvio)
        audioEffects.setAudio();

        jPanelOptions.setVisible(true);
        btnBack.grabFocus();
    }//end method impostazioniHandler()

    private void backHandler() {
        jPanelOptions.setVisible(false);
        //Chiudo il file e lo stream audio
        audioEffects.audioEffectsStop();

        jPanelButton.setVisible(true);
        btnOptions.grabFocus();
    }//end method backHandler()

    private void quitHandler() {
        System.exit(0);
    }//end method quitHandler()

    //Metodo richiamato quando si muove la JSliderBar
    @Override
    public void stateChanged(ChangeEvent e) {
        //Controllo la sorgente che ha mosso la JSliderBar
        if (e.getSource() == sliderVolumeMusic) {
            volumeMusic = sliderVolumeMusic.getValue();
            audioMusic.setAudioVolume(volumeMusic);
        } else if (e.getSource() == sliderVolumeEffects) {
            volumeEffects = sliderVolumeEffects.getValue();
            //Avvio l'audio in loop
            audioEffects.audioLoop(volumeEffects);
        }
    }//end method stateChanged()

    public static float getVolumeMusica() {
        return (float) volumeMusic;
    }//end method getVolumeMusica()

    public static float getVolumeEffetti() {
        return (float) volumeEffects;
    }//end method getVolumeEffetti()

    //--------------------------------------------------------------------------
    // Sezione Homepage di quando si preme esc in game
    public void setVisibleOptionsESC(Gameplay gameplay) {
        jpanel.setVisible(true);
        setOptionESC();
        repaint();
    }

    private void setOptionESC() {
        buttonSettings(btnSaveGame);
        buttonSettings(btnPlay);

        //Ordino e rimuovo i pulsanti non utili
        //Rimuovo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.remove(btnNewGame);
        jPanelButton.remove(btnFastMode);
        jPanelButton.remove(btnResumeGame);
        jPanelButton.remove(btnOptions);
        jPanelButton.remove(btnQuit);

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.add(btnPlay);
        jPanelButton.add(btnSaveGame);
        jPanelButton.add(btnOptions);
        jPanelButton.add(btnQuit);

        jPanelButton.setVisible(true);

        jpanel.add(jPanelButton);

        inOptions = true;
        btnPlay.grabFocus();
    }

    private void playHandler() {
        gameplay.playGame();
        jpanel.remove(jPanelButton);
        jPanelButton.setVisible(false);
        jpanel.setVisible(false);
        inOptions = false;

        //Avvio la schermata del gioco
        gui.setVisibleDrawingPanel();
    }

    private void saveHandler() {

        if (gameplay.saveGame()) {
            //Salvataggio eseguito con successo
            jpanel.remove(jPanelButton);
            jPanelButton.setVisible(false);
            jpanel.setVisible(false);
            inOptions = false;

            //Avvio la schermata del gioco
            gui.setVisibleDrawingPanel();
        } else {
            //Salvataggio non eseguito
        }

    }//end method saveHandler()
    //--------------------------------------------------------------------------

}//end class
