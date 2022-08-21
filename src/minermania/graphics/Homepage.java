package minermania.graphics;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.GridLayout;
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
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import minermania.Gameplay;
import minermania.events.PopUp;
import minermania.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import static minermania.graphics.DrawingPanel.resizeImage;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;
import minermania.sounds.ThreadAudio;

public class Homepage extends JPanel implements ChangeListener {

    private static int volume = 4;
    public static boolean inOptions = true;

    private ThreadAudio audioTest = new ThreadAudio("./src/minermania/sounds/clip/sound_test.wav", 10000);

    private JButton btnNewGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/newGame.png"));
    private JButton btnResumeGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/resume.png"));
    private JButton btnOptions = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/options.png"));
    private JButton btnQuit = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/quit.png"));
    private JButton btnQuitOptions = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/quit.png"));
    private JButton btnBack = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/back.png"));

    private JButton btnSaveGame = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/save.png"));
    private JButton btnPlay = new JButton(new ImageIcon("./src/minermania/graphics/textures/icons/play.png"));

    private Inventory inventory;
    private Matrix matrix;
    private Player player;
    private Gameplay gameplay;

    private static BufferedImage backgroundTexture;

    private JSlider sliderVolumeAudio = new JSlider(JSlider.HORIZONTAL, -40, 6, volume);
    private JLabel labelVolume = new JLabel("Imposta il volume");

    private JPanel jpanel = new JPanel();

    private JPanel jPanelButton = new JPanel(new GridLayout(0, 1, 20, 10));
    private JPanel jPanelOptions = new JPanel(new GridLayout(0, 1, 20, 1));
    private JPanel jPanelOptionsImage = new JPanel(new GridLayout(0, 1, 1, 1));
    private JPanel jPanelVolume = new JPanel(new GridLayout(0, 2, 1, 1));
    private JPanel jPanelBack = new JPanel(new GridLayout(0, 2, 1, 1));

    public Homepage(Gameplay gameplay) {
        setGameplay(gameplay);

        setBackgroundTexture(3);

        buttonSettings(btnNewGame);
        buttonSettings(btnResumeGame);
        buttonSettings(btnOptions);
        buttonSettings(btnBack);
        buttonSettings(btnQuit);
        buttonSettings(btnQuitOptions);
        //back.setBorderPainted(false);

        btnNewGame.addActionListener(e -> newGameHandler());
        btnResumeGame.addActionListener(e -> resumeGameHandler());
        btnOptions.addActionListener(e -> optionsHandler());
        btnBack.addActionListener(e -> backHandler());
        btnQuit.addActionListener(e -> quitHandler());
        btnQuitOptions.addActionListener(e -> quitHandler());
        btnPlay.addActionListener(e -> playHandler());
        btnSaveGame.addActionListener(e -> saveHandler());

        //Aggiungo i bottoni al jpanel adibito per i pulsanti
        jPanelButton.add(btnNewGame);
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

    private void setGameplay(Gameplay gameplay) {
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
        this.gameplay = gameplay;
    }//end method setAttributi()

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
        }
    }//end method setSfondo()

    private void optionsAspect() {
        String optionsTemplatePath = "./src/minermania/graphics/textures/background/optionsTemplate.png";
        JLabel optionsTemplateImage;
        try {
            //Inserisco l'immagine nella JLabel
            optionsTemplateImage = new JLabel(new ImageIcon(resizeImage(ImageIO.read(new File(optionsTemplatePath)), 320, 140)));
            jPanelOptionsImage.add(optionsTemplateImage);

            optionsTemplateImage.setBorder(BorderFactory.createEmptyBorder());

        } catch (IOException ex) {
            Logger.getLogger(Homepage.class.getName()).log(Level.SEVERE, null, ex);
        }

        //Impostazioni dello slider
        sliderVolumeAudio.addChangeListener(this);
        //sliderVolumeAudio.setMajorTickSpacing(25);
        sliderVolumeAudio.setPaintLabels(true);
        sliderVolumeAudio.setPaintTicks(true);

        //Selezione font-text
        labelVolume.setFont(new Font("Serif", Font.BOLD, 20));

        labelVolume.setBorder(BorderFactory.createEmptyBorder());
        sliderVolumeAudio.setBorder(BorderFactory.createEmptyBorder());

        jPanelVolume.add(labelVolume);
        jPanelVolume.add(sliderVolumeAudio);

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
        jpanel.remove(jPanelButton);
        jpanel.setVisible(false);
        inOptions = false;
        //Avvio la schermata del gioco
        gameplay.setVisibleGame();
    }//end method newGameHandler()

    private void resumeGameHandler() {
        PopUp popUp = new PopUp();
        ReadJSON readJSON = new ReadJSON();

        if (!readJSON.readFile()) {
            popUp.showPopUpErrorMessage("Salvataggio non presente o corrotto", "Errore", popUp.setIconPopUp("noFind.png"));
        } else {
            matrix = readJSON.getMatrix();
            player = readJSON.getPlayer();
            inventory = readJSON.getInventory();

            matrix.setXY((int) (Matrix.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);

            //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
            player.setXY(Matrix.COLUMNS / 2, -1);

            gameplay.setMatrix(matrix);
            gameplay.setPlayer(player);
            gameplay.setInventory(inventory);

            gameplay.refreshGUI(matrix, player);
            gameplay.refreshTopPanel();
        }
        jpanel.remove(jPanelButton);
        jpanel.setVisible(false);
        inOptions = false;

        gameplay.setVisibleGame();
    }//end method resumeGameHandler()

    private void optionsHandler() {
        jPanelButton.setVisible(false);

        //Apro il file e lo stream audio (ma non lo avvio)
        audioTest.setTestAudio();

        jPanelOptions.setVisible(true);
        btnBack.grabFocus();
    }//end method impostazioniHandler()

    private void backHandler() {
        jPanelOptions.setVisible(false);
        //Chiudo il file e lo stream audio
        audioTest.testAudioStop();

        jPanelButton.setVisible(true);
        btnOptions.grabFocus();
    }//end method backHandler()

    private void quitHandler() {
        System.exit(0);
    }//end method quitHandler()

    //Metodo richiamato quando si muove la JSliderBar
    @Override
    public void stateChanged(ChangeEvent e) {
        volume = sliderVolumeAudio.getValue();
        //Avvio l'audio in loop
        audioTest.testAudioLoop();
    }//end method stateChanged()

    public static float getVolume() {
        return (float) volume;
    }//end method getVolume()

    //--------------------------------------------------------------------------
    // Sezione Homepage di quando si preme esce in game
    public void setVisibleOptionsESC(Gameplay gameplay) {
        setGameplay(gameplay);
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
        jpanel.remove(jPanelButton);
        jPanelButton.setVisible(false);
        jpanel.setVisible(false);
        inOptions = false;

        //Avvio la schermata del gioco
        gameplay.setVisibleGame();
    }

    private void saveHandler() {
        try {
            new WriteJSON().writeFile(matrix, inventory, player);
        } catch (IOException ex) {
            String message = "Errore nel salvataggio del gioco";
            //showPopUpErrorMessage(message, title, setIconPopUp("noSavedGame.png"));
        }

        jpanel.remove(jPanelButton);
        jPanelButton.setVisible(false);
        jpanel.setVisible(false);
        inOptions = false;

        //Avvio la schermata del gioco
        gameplay.setVisibleGame();
    }
    //--------------------------------------------------------------------------
    
}//end class
