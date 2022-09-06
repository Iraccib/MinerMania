package minermania.graphics;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import minermania.Gameplay;
import static minermania.graphics.DrawingPanel.resizeImage;
import minermania.sounds.ThreadAudio;
import static minermania.graphics.WindowInteraction.ICONSPATH;
import minermania.placeables.elements.Dirt;
import static minermania.Gameplay.inOptions;

public class Homepage extends JPanel implements ChangeListener, FocusListener, MouseListener, KeyListener {

    private static int volumeMusic = -15;//Volume espresso in dB
    private static int volumeEffects = 4;//Volume espresso in dB

    public static final int MINIMUM_VOLUME = -40;
    public static final int MAXIMUM_VOLUME = 6;
    public static boolean fastMode = false;

    private static final ImageIcon btnNewGameIconNoFocus = new ImageIcon(ICONSPATH + "newGame_noFocus.png");
    private static final ImageIcon btnFastModeOffIconNoFocus = new ImageIcon(ICONSPATH + "fastMode_off_noFocus.png");
    private static final ImageIcon btnFastModeOnIconNoFocus = new ImageIcon(ICONSPATH + "fastMode_on_noFocus.png");
    private static final ImageIcon btnResumeGameIconNoFocus = new ImageIcon(ICONSPATH + "resume_noFocus.png");
    private static final ImageIcon btnOptionsIconNoFocus = new ImageIcon(ICONSPATH + "options_noFocus.png");
    private static final ImageIcon btnQuitIconNoFocus = new ImageIcon(ICONSPATH + "quit_noFocus.png");
    private static final ImageIcon btnBackIconNoFocus = new ImageIcon(ICONSPATH + "back_noFocus.png");
    private static final ImageIcon btnSaveGameIconNoFocus = new ImageIcon(ICONSPATH + "save_noFocus.png");
    private static final ImageIcon btnPlayIconNoFocus = new ImageIcon(ICONSPATH + "play_noFocus.png");

    private static final ImageIcon btnNewGameIconFocus = new ImageIcon(ICONSPATH + "newGame_focus.png");
    private static final ImageIcon btnFastModeOffIconFocus = new ImageIcon(ICONSPATH + "fastMode_off_focus.png");
    private static final ImageIcon btnFastModeOnIconFocus = new ImageIcon(ICONSPATH + "fastMode_on_focus.png");
    private static final ImageIcon btnResumeGameIconFocus = new ImageIcon(ICONSPATH + "resume_focus.png");
    private static final ImageIcon btnOptionsIconFocus = new ImageIcon(ICONSPATH + "options_focus.png");
    private static final ImageIcon btnQuitIconFocus = new ImageIcon(ICONSPATH + "quit_focus.png");
    private static final ImageIcon btnBackIconFocus = new ImageIcon(ICONSPATH + "back_focus.png");
    private static final ImageIcon btnSaveGameIconFocus = new ImageIcon(ICONSPATH + "save_focus.png");
    private static final ImageIcon btnPlayIconFocus = new ImageIcon(ICONSPATH + "play_focus.png");

    private JButton btnNewGame = new JButton(btnNewGameIconNoFocus);
    private JButton btnFastMode = new JButton(btnFastModeOffIconNoFocus);
    private JButton btnResumeGame = new JButton(btnResumeGameIconNoFocus);
    private JButton btnOptions = new JButton(btnOptionsIconNoFocus);
    private JButton btnQuit = new JButton(btnQuitIconNoFocus);
    private JButton btnQuitOptions = new JButton(btnQuitIconNoFocus);
    private JButton btnBack = new JButton(btnBackIconNoFocus);

    private JButton btnSaveGame = new JButton(btnSaveGameIconNoFocus);
    private JButton btnPlay = new JButton(btnPlayIconNoFocus);

    private Gameplay gameplay;
    private MainGUI gui;

    private static BufferedImage backgroundTexture;

    private ThreadAudio audioMusic = new ThreadAudio("soundtrack.wav", 45 * 1000);
    private JSlider sliderVolumeMusic = new JSlider(JSlider.HORIZONTAL, MINIMUM_VOLUME, MAXIMUM_VOLUME, volumeMusic);
    private JLabel lblVolumeMusic = new JLabel("MUSIC SOUND");

    private ThreadAudio audioEffects = new ThreadAudio(Dirt.AUDIONAME, 2 * 1000);
    private JSlider sliderVolumeEffects = new JSlider(JSlider.HORIZONTAL, MINIMUM_VOLUME, MAXIMUM_VOLUME, volumeEffects);
    private JLabel lblVolumeEffects = new JLabel("EFFECTS SOUND");

    private JPanel jPanel = new JPanel();

    private JPanel jPanelButton = new JPanel(new GridLayout(0, 1, 20, 10));
    private JPanel jPanelOptions = new JPanel(new GridLayout(0, 1, 20, 1));
    private JPanel jPanelOptionsImage = new JPanel(new GridLayout(0, 1, 1, 1));
    private JPanel jPanelSpinner = new JPanel(new GridLayout(3, 0, 1, 1));
    private JPanel jPanelRadioButton = new JPanel(new GridLayout(0, 4, 0, 1));
    private JPanel jPanelVolume = new JPanel(new GridLayout(0, 2, 1, 1));
    private JPanel jPanelBack = new JPanel(new GridLayout(0, 2, 1, 1));

    private JLabel lblRowsColumns = new JLabel("Dimensione matrice sottosuolo (righe x colonne):");

    private SpinnerModel smRows = new SpinnerNumberModel(
            50, //Default value
            0, //Min value
            32000, //Max value
            1 //Step
    );
    private SpinnerModel smColumns = new SpinnerNumberModel(
            100, //Default value
            0, //Min value
            32000, //Max value
            1 //Step
    );
    private JSpinner jspinnerRows = new JSpinner(smRows);
    private JSpinner jspinnerColumns = new JSpinner(smColumns);
    private JLabel lblDifficulty = new JLabel("Difficoltà:");
    private JRadioButton jRadioButtonEasyDifficulty = new JRadioButton("Facile", true);
    private JRadioButton jRadioButtonMediumDifficulty = new JRadioButton("Medio");
    private JRadioButton jRadioButtonHardDifficulty = new JRadioButton("Difficile");
    //Necessario per raggruppare i JRadioButton
    private ButtonGroup difficultyJRadioButtons = new ButtonGroup();

    public Homepage(Gameplay gameplay, MainGUI gui) {

        audioMusic.setAudioPlayer();
        audioMusic.audioLoop(volumeMusic);

        this.gameplay = gameplay;
        this.gui = gui;

        //raggruppo i JRadioButton
        difficultyJRadioButtons.add(jRadioButtonEasyDifficulty);
        difficultyJRadioButtons.add(jRadioButtonMediumDifficulty);
        difficultyJRadioButtons.add(jRadioButtonHardDifficulty);

        setBackgroundTexture(1);

        buttonSettings(btnNewGame);
        buttonSettings(btnFastMode);
        buttonSettings(btnResumeGame);
        buttonSettings(btnOptions);
        buttonSettings(btnBack);
        buttonSettings(btnQuit);
        buttonSettings(btnQuitOptions);

        //Associo un metodo alla pressione del pulsante (Lambda Expression)
        btnNewGame.addActionListener(e -> newGameHandler());
        btnFastMode.addActionListener(e -> fastModeHandler());
        btnResumeGame.addActionListener(e -> resumeGameHandler());
        btnOptions.addActionListener(e -> optionsHandler());
        btnBack.addActionListener(e -> backHandler());
        btnQuit.addActionListener(e -> quitHandler());
        btnQuitOptions.addActionListener(e -> quitHandler());
        btnPlay.addActionListener(e -> playHandler());
        btnSaveGame.addActionListener(e -> saveHandler());

        btnBack.addKeyListener(this);
        btnPlay.addKeyListener(this);

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.add(btnNewGame);
        jPanelButton.add(btnFastMode);
        jPanelButton.add(btnResumeGame);
        jPanelButton.add(btnOptions);
        jPanelButton.add(btnQuit);

        jPanel.add(jPanelButton);
        add(jPanel);

        optionsAspect();

        jPanelSettings(jPanel);
        jPanelSettings(jPanelButton);
        jPanelOptions.setBorder(BorderFactory.createEmptyBorder(
                10, //top
                10, //left
                0, //bottom
                10) //right
        );
    }//end constructor

    //Rimuove tutte le parti decorative del pulsante
    private void buttonSettings(JButton button) {
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.addFocusListener(this);
        button.addMouseListener(this);
    }//end method settingsPulsante()

    private void jPanelSettings(JPanel jpanel) {
        jpanel.setOpaque(false);
    }

    private void jSliderSettings(JSlider slider) {
        slider.addChangeListener(this);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setBorder(BorderFactory.createEmptyBorder());
    }//end method jSliderSettings()

    private void jLabelSettings(JLabel jLabel) {
        jLabel.setFont(new Font("Serif", Font.BOLD, 20));
        jLabel.setBorder(BorderFactory.createEmptyBorder());
    }//end method jLabelSettings()

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundTexture, 0, 0, null);
    }//end method paintComponent()

    //Imposta lo sfondo di homepage
    private void setBackgroundTexture(int sfondoID) {
        String backgroundTexturePath = "./src/minermania/graphics/textures/background/background" + sfondoID + ".png";
        try { //Gestione delle img_templateTasti
            backgroundTexture = resizeImage(ImageIO.read(new File(backgroundTexturePath)), 1060, 960);
        } catch (IOException e) {
            gameplay.error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
        }
    }//end method setBackgroundTexture()

    //Il metodo si occupa della parte grafica di options (richiamato solo quando si avvia il programma)
    private void optionsAspect() {
        String optionsTemplatePath = "./src/minermania/graphics/textures/background/optionsTemplate.png";
        JLabel optionsTemplateImage;
        try {
            //Inserisco l'immagine nella JLabel
            optionsTemplateImage = new JLabel(new ImageIcon(resizeImage(ImageIO.read(new File(optionsTemplatePath)), 320, 140)));
            jPanelOptionsImage.add(optionsTemplateImage);

            optionsTemplateImage.setBorder(BorderFactory.createEmptyBorder());

        } catch (IOException ex) {
            gameplay.error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
        }

        //Impostazioni dello slider
        jSliderSettings(sliderVolumeMusic);
        jSliderSettings(sliderVolumeEffects);

        //Selezione font-text
        jLabelSettings(lblVolumeMusic);
        jLabelSettings(lblVolumeEffects);

        //Impostazioni dimensione matrice
        jLabelSettings(lblRowsColumns);
        jPanelSpinner.add(lblRowsColumns);
        jPanelSpinner.add(jspinnerRows);
        jPanelSpinner.add(jspinnerColumns);

        //Impostazioni difficoltà
        jLabelSettings(lblDifficulty);
        jPanelRadioButton.add(lblDifficulty);
        jPanelRadioButton.add(jRadioButtonEasyDifficulty);
        jPanelRadioButton.add(jRadioButtonMediumDifficulty);
        jPanelRadioButton.add(jRadioButtonHardDifficulty);

        jPanelVolume.add(lblVolumeMusic);
        jPanelVolume.add(sliderVolumeMusic);
        jPanelVolume.add(lblVolumeEffects);
        jPanelVolume.add(sliderVolumeEffects);

        btnBack.setPreferredSize(new Dimension(20, 20));
        jPanelBack.add(btnBack);
        jPanelBack.add(btnQuitOptions);

        jPanelOptions.add(jPanelOptionsImage);
        jPanelOptions.add(jPanelSpinner);
        jPanelOptions.add(jPanelRadioButton);
        jPanelOptions.add(jPanelVolume);
        jPanelOptions.add(jPanelBack);

        jPanel.add(jPanelOptions);

        jPanelOptions.setVisible(false);
    }//end method optionsAspect()

    private void newGameHandler() {
        gameplay.setGameMode(fastMode);
        jPanel.remove(jPanelButton);
        jPanel.setVisible(false);
        inOptions = false;

        //Impostazioni dimensione matrice
        jPanelSpinner.remove(lblRowsColumns);
        jPanelSpinner.remove(jspinnerRows);
        jPanelSpinner.remove(jspinnerColumns);

        //Impostazioni difficoltà
        jPanelRadioButton.remove(lblDifficulty);
        jPanelRadioButton.remove(jRadioButtonEasyDifficulty);
        jPanelRadioButton.remove(jRadioButtonMediumDifficulty);
        jPanelRadioButton.remove(jRadioButtonHardDifficulty);

        int rows = (int) smRows.getValue();
        int columns = (int) smColumns.getValue();
        int difficultyLevel = 0;
        if (jRadioButtonMediumDifficulty.isSelected()) {
            difficultyLevel = 1;
        } else if (jRadioButtonHardDifficulty.isSelected()) {
            difficultyLevel = 2;
        }
        if (gameplay.newGame(rows, columns, difficultyLevel)) {
            //Avvio la schermata del gioco
            gui.setVisibleDrawingPanel();
        }
    }//end method newGameHandler()

    private void fastModeHandler() {
        fastMode = !fastMode;
        if (fastMode) {
            //disegno immagine Fast Mode: ON
            //Controllo se ha il focus
            if (btnFastMode.isFocusOwner()) {
                btnFastMode.setIcon(btnFastModeOnIconFocus);
            } else {
                btnFastMode.setIcon(btnFastModeOnIconNoFocus);
            }
        } else {
            //disegno immagine Fast Mode: OFF
            if (btnFastMode.isFocusOwner()) {
                btnFastMode.setIcon(btnFastModeOffIconFocus);
            } else {
                btnFastMode.setIcon(btnFastModeOffIconNoFocus);
            }
        }
    }//end method fastModeHandler()

    private void resumeGameHandler() {
        gameplay.setGameMode(fastMode);
        if (gameplay.resumeGame()) {
            jPanel.remove(jPanelButton);
            jPanel.setVisible(false);
            inOptions = false;
            gui.setVisibleDrawingPanel();
        }
    }//end methdo resumeGameHandler()

    private void optionsHandler() {
        jPanelButton.setVisible(false);

        //Apro il file e lo stream audio (ma non lo avvio)
        audioEffects.setAudioPlayer();

        jPanelOptions.setVisible(true);
        btnBack.grabFocus();
    }//end method optionsHandler()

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

    public static float getVolumeMusic() {
        return (float) volumeMusic;
    }//end method getVolumeMusic()

    public static float getVolumeEffects() {
        return (float) volumeEffects;
    }//end method getVolumeEffects()

    //--------------------------------------------------------------------------
    // Sezione Homepage di quando si preme ESC in game
    public void setVisibleOptionsESC(Gameplay gameplay) {
        jPanel.setVisible(true);
        setOptionESC();
        repaint();
    }//end method setVisibleOptionsESC()

    //Imposta la schermata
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

        //Rimuovo sezioni del pulsante options non più utili
        jPanelOptions.remove(jPanelSpinner);
        jPanelOptions.remove(jPanelRadioButton);

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.add(btnPlay);
        jPanelButton.add(btnSaveGame);
        jPanelButton.add(btnOptions);
        jPanelButton.add(btnQuit);

        jPanelButton.setVisible(true);

        jPanel.add(jPanelButton);

        inOptions = true;
        btnPlay.grabFocus();
    }//end method setOptionESC()

    private void playHandler() {
        gameplay.playGame();
        jPanel.remove(jPanelButton);
        jPanelButton.setVisible(false);
        jPanel.setVisible(false);
        inOptions = false;

        //Avvio la schermata del gioco
        gui.setVisibleDrawingPanel();
    }//end method playHandler()

    private void saveHandler() {
        if (gameplay.saveGame()) {
            //Salvataggio eseguito con successo
            jPanel.remove(jPanelButton);
            jPanelButton.setVisible(false);
            jPanel.setVisible(false);
            inOptions = false;

            //Avvio la schermata del gioco
            gui.setVisibleDrawingPanel();
        } else {
            gameplay.error("<html>Si è verificato un errore nel salvataggio della partita.<br>Si prega di contattare gli sviluppatori.</html>");
        }
    }//end method saveHandler()
    //--------------------------------------------------------------------------

    //--------------------------------------------------------------------------
    //Metodi che gestiscono il focus e i movimenti del mouse
    @Override
    public void focusGained(FocusEvent e) {
        changeButtonIconToFocus((JButton) e.getSource());
    }

    @Override
    public void focusLost(FocusEvent e) {
        changeButtonIconToNoFocus((JButton) e.getSource());
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        changeButtonIconToFocus((JButton) e.getSource());
    }

    @Override
    public void mouseExited(MouseEvent e) {
        changeButtonIconToNoFocus((JButton) e.getSource());
    }

    private void changeButtonIconToFocus(JButton button) {
        if (button.getIcon() == btnNewGameIconNoFocus) {
            button.setIcon(btnNewGameIconFocus);
        } else if (button.getIcon() == btnResumeGameIconNoFocus) {
            button.setIcon(btnResumeGameIconFocus);
        } else if (button.getIcon() == btnBackIconNoFocus) {
            button.setIcon(btnBackIconFocus);
        } else if (button.getIcon() == btnOptionsIconNoFocus) {
            button.setIcon(btnOptionsIconFocus);
        } else if (button.getIcon() == btnQuitIconNoFocus) {
            button.setIcon(btnQuitIconFocus);
        } else if (button.getIcon() == btnFastModeOffIconNoFocus) {
            button.setIcon(btnFastModeOffIconFocus);
        } else if (button.getIcon() == btnFastModeOnIconNoFocus) {
            button.setIcon(btnFastModeOnIconFocus);
        } else if (button.getIcon() == btnPlayIconNoFocus) {
            button.setIcon(btnPlayIconFocus);
        } else if (button.getIcon() == btnSaveGameIconNoFocus) {
            button.setIcon(btnSaveGameIconFocus);
        }
    }//end method changeButtonIconToFocus()

    private void changeButtonIconToNoFocus(JButton button) {
        if (button.getIcon() == btnNewGameIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnNewGameIconNoFocus);
        } else if (button.getIcon() == btnResumeGameIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnResumeGameIconNoFocus);
        } else if (button.getIcon() == btnBackIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnBackIconNoFocus);
        } else if (button.getIcon() == btnOptionsIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnOptionsIconNoFocus);
        } else if (button.getIcon() == btnQuitIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnQuitIconNoFocus);
        } else if (button.getIcon() == btnFastModeOffIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnFastModeOffIconNoFocus);
        } else if (button.getIcon() == btnFastModeOnIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnFastModeOnIconNoFocus);
        } else if (button.getIcon() == btnPlayIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnPlayIconNoFocus);
        } else if (button.getIcon() == btnSaveGameIconFocus && !button.isFocusOwner()) {
            button.setIcon(btnSaveGameIconNoFocus);
        }
    }//end method changeButtonIconToNoFocus()
    //--------------------------------------------------------------------------

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            if (e.getSource() == btnBack) {
                btnBack.doClick();
            } else if (e.getSource() == btnPlay) {
                btnPlay.doClick();
            }
        }
    }//end method keyPressed()

    public void stopAudioMusic() {
        audioMusic.audioEffectsStop();
    }

    //Metodi non usati:
    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

}//end class
