package minermania.graphics;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import minermania.Gameplay;
import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import static minermania.graphics.DrawingPanel.resizeImage;
import static minermania.graphics.Homepage.fastMode;
import static minermania.graphics.TopPanel.BACKGROUND_COLOR;
import minermania.placeables.elements.*;
import minermania.player.*;
import static minermania.player.Upgrade.*;

public class WindowInteraction extends JPanel {

    public static final String ICONSPATH = "./src/minermania/graphics/textures/icons/";

    public static final String GAS_STATION = "Gas Station";
    public static final String SHOP = "Shop";
    public static final String UPGRADE_STATION = "Upgrade Station";
    public static final String GAME_OVER = "Game Over";
    public static final String NO_FUEL = "No Fuel";
    
    GridBagConstraints topLeftCell = new GridBagConstraints();
    GridBagConstraints topRightCell = new GridBagConstraints();
    GridBagConstraints btnElementOneCell = new GridBagConstraints();
    GridBagConstraints btnElementTwoCell = new GridBagConstraints();
    GridBagConstraints btnElementThreeCell = new GridBagConstraints();

    private Gameplay gameplay;
    private Inventory inventory;
    private Player player;

    private JLabel lblText = new JLabel();
    private JLabel lblImage = new JLabel();

    private static ImageIcon lblNoCoins;
    private static ImageIcon lblFuel;
    private static ImageIcon lblNoFuel;
    private static ImageIcon lblError;
    private static ImageIcon lblCoins;
    private static ImageIcon lblStone;
    private static ImageIcon lblNoStone;
    private static ImageIcon lblDiamond;
    private static ImageIcon lblNoDiamond;
    private static ImageIcon lblLevelUp;
    private static ImageIcon lblUpgradeFuel;
    private static ImageIcon lblUpgradePickaxe;
    private static ImageIcon lblTexture;
    private static ImageIcon lblGameOver;

    private JButton btnElementOne = new JButton();
    private JButton btnElementTwo = new JButton();
    private JButton btnElementThree = new JButton();

    private String message;
    private final MainGUI gui;

    private boolean interactionGasStation = false;
    private boolean interactionShop = false;
    private boolean interactionUpgradeStation = false;
    private boolean interactionNoFuel = false;
    private boolean interactionGameOver = false;
    private boolean error = false;
    private int interationStep = 1;
    private int quantity;
    private int selectedTextures;

    private SpinnerModel modelStone = new SpinnerNumberModel(20, //initial value
            20, //min
            1000000, //max
            20); //step

    private SpinnerModel modelDiamond = new SpinnerNumberModel(1, //initial value
            1, //min
            200, //max
            1); //step

    private JSpinner spinner = new JSpinner(modelStone);

    private Upgrade upgrade;
    
    public static final String[] TEXTURELIST = {"1", "2", "3", "4", "5", "6"};
    
    JComboBox otherComboBox = new JComboBox(TEXTURELIST);
    JComboBox textureComboBox = new JComboBox(otherComboBox.getModel());

    public WindowInteraction(MainGUI gui) {
        try {
            lblNoCoins = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "noCoins.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblFuel = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "fuelTank.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblNoFuel = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "noFuelTank.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblError = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "error.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblCoins = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "coins.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblStone = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "stone.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblNoStone = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "noStone.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblDiamond = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "diamond.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblNoDiamond = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "noDiamond.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblLevelUp = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "levelUp.png")), TEXTUREHEIGHTWIDHT * 2, TEXTUREHEIGHTWIDHT));
            lblUpgradeFuel = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "upgradeFuelTank.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblUpgradePickaxe = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "upgradePickaxe.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblTexture = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "texture.png")), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT));
            lblGameOver = new ImageIcon(resizeImage(ImageIO.read(new File(ICONSPATH + "gameOver.png")), TEXTUREHEIGHTWIDHT * 2, TEXTUREHEIGHTWIDHT));
        } catch (IOException ex) {
            gameplay.error("<html>Si è verificato un errore nella lettura delle icone.<br>Si prega di contattare gli sviluppatori.</html>");
        }
        
        setLayout(new GridBagLayout());

        textureComboBox.setSelectedIndex(1);
        textureComboBox.setEditable(true);
        textureComboBox.setFocusable(false);

        this.gui = gui;
        
        lblImage.setHorizontalAlignment(SwingConstants.CENTER);
        lblImage.setVerticalAlignment(SwingConstants.CENTER);

        btnElementOne.addActionListener(e -> buttonOneHandler());
        btnElementTwo.addActionListener(e -> buttonTwoHandler());
        btnElementThree.addActionListener(e -> buttonThreeHandler());
        
        btnElementOne.setSize(new Dimension(80, 25));
        btnElementTwo.setSize(new Dimension(80, 25));
        btnElementThree.setSize(new Dimension(80, 25));
        spinner.setSize(new Dimension(80, 25));
        
        topLeftCell.anchor = GridBagConstraints.LINE_START;
        topLeftCell.gridx = 0; topLeftCell.gridy = 0; topLeftCell.gridwidth = 3;
        add(lblText, topLeftCell);
        
        topLeftCell.anchor = GridBagConstraints.LINE_END;
        topRightCell.gridx = 3; topRightCell.gridy = 0; topRightCell.gridwidth = 3;
        add(lblImage, topRightCell);
        
        btnElementOneCell.anchor = GridBagConstraints.LINE_START;
        btnElementOneCell.fill = GridBagConstraints.HORIZONTAL;
        btnElementOneCell.ipadx = 80; btnElementOneCell.ipady = 8;
        btnElementOneCell.insets = new Insets(10, 0, 0, 5);
        btnElementOneCell.gridx = 0; btnElementOneCell.gridy = 1; btnElementOneCell.gridwidth = 2;
        add(btnElementOne, btnElementOneCell);
        
        btnElementTwoCell.fill = GridBagConstraints.HORIZONTAL;
        btnElementTwoCell.ipadx = 80; btnElementTwoCell.ipady = 8;
        btnElementTwoCell.insets = new Insets(10, 0, 0, 0);
        btnElementTwoCell.gridx = 2; btnElementTwoCell.gridy = 1; btnElementTwoCell.gridwidth = 2;
        add(btnElementTwo, btnElementTwoCell);
        
        btnElementThreeCell.anchor = GridBagConstraints.LINE_END;
        btnElementThreeCell.fill = GridBagConstraints.HORIZONTAL;
        btnElementThreeCell.ipadx = 80; btnElementThreeCell.ipady = 8;
        btnElementThreeCell.insets = new Insets(10, 5, 0, 0);
        btnElementThreeCell.gridx = 4; btnElementThreeCell.gridy = 1; btnElementThreeCell.gridwidth = 2;
        add(btnElementThree, btnElementThreeCell);
       
        setBackground(BACKGROUND_COLOR);
    }//end constructor

    public void setUpgrade(Gameplay gameplay) {
        upgrade = new Upgrade(gameplay.getPlayer(), gameplay.getInventory());
    }

    //Metodo che gestisce l'interazione con la Gas Station
    private void gasStationAction() {
        String[] choiches = {"Compra", "Esci"};

        message = "<html> Vuoi fare rifornimento? <br> Costo: " + FUELCOST + " monete </html>";
        
        setAllButtonsVisible();
        
        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        
        remove(btnElementThree);

        lblText.setText(message);
        lblImage.setIcon(lblFuel);
        interactionGasStation = true;
    }

    //Metodo che gestisce l'interazione con lo shop
    private void shopAction() {
        String[] choiches = {"Pietre", "Diamanti", "Esci"};
        message = "Decidi cosa convertire in oro";

        setAllButtonsVisible();
        
        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        btnElementThree.setText(choiches[2]);

        lblText.setText(message);
        lblImage.setIcon(lblCoins);
        interactionShop = true;
    }

    //Metodo che gestisce l'interazione con l'Upgrade Station
    private void upgradeStationAction() {
        String[] choiches = {"Carburante", "Potenza", "Texture"};
        message = "Quale upgrade vuoi fare?";
        
        setAllButtonsVisible();

        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        btnElementThree.setText(choiches[2]);

        lblText.setText(message);
        lblImage.setIcon(lblLevelUp);

        interactionUpgradeStation = true;
    }

    //Metodo chiamato quando si fa un interazione con una struttura
    public void setVisibleWindow(Gameplay gameplay, String interaction) {
        setGameplay(gameplay);
        action(interaction);
        setVisible(true);
        //repaint();
    }

    //Salvo gli attributi
        public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
        upgrade.setPlayer(player);
        upgrade.setInventory(inventory);
    }//end method setGameplay()

    private void buttonOneHandler() {
        if (interactionGasStation) {//Seleziono di fare carburante
            //Detraggo i coins necessari
            if (!inventory.detractCoins(FUELCOST)) {
                message = "Monete NON sufficienti";
                lblText.setText(message);
                lblImage.setIcon(lblNoCoins);

                remove(btnElementOne);
                remove(btnElementTwo);
                btnElementThree.setText("Esci");
                add(btnElementThree, btnElementTwoCell);
                interationStep++;
            } else {//Monete sufficienti
                //Faccio rifornimento al massimo
                player.setFuel(player.getFuelMax());
                gameplay.refreshTopPanel();
                endInteraction();
                interactionGasStation = false;
            }
        }

        if (interactionShop) {//Seleziono lo shop
            switch (interationStep) {
                case 1 -> {
                    //Seleziono la pietra
                    String[] choiches = {"Converti", "Esci"};
                    message = "<html> Tasso di cambio " + Stone.VALUE + "  Pietre -> 1 Moneta <br> Quante pietre vuoi convertire in monete? </html>";
                    remove(btnElementTwo);
                    remove(btnElementOne);

                    spinner.setModel(modelStone);
                    
                    add(spinner, btnElementOneCell);
                    add(btnElementOne, btnElementTwoCell);

                    lblText.setText(message);
                    lblImage.setIcon(lblStone);

                    btnElementOne.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);
                    interationStep = 2;
                }

                case 2 -> {
                    //Decido di convertire le pietre
                    quantity = (int) spinner.getValue();
                    remove(spinner);
                    if (!inventory.detractStones(quantity)) {
                        message = "NON hai abbastanza pietre";
                        lblText.setText(message);
                        lblImage.setIcon(lblNoStone);
                        
                        remove(btnElementOne);
                        remove(spinner);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);
                    } else {
                        inventory.addMultipleCoins(quantity / Stone.VALUE);
                        endInteraction();
                        recoveryFromRemovalThirdButton();
                        interactionShop = false;
                    }
                }

            }
        }

        if (interactionUpgradeStation) {//Seleziono Upgrade Station

            switch (interationStep) {//Seleziono di potenziare il carburante
                case 1 -> {
                    //Ottengo il valore del prossimo upgrade del carburante
                    int fuelUpgrade = upgrade.getFuelUpgrade();
                    if (fuelUpgrade != -1) { //Controllo se NON sono al livello massimo
                        message = "<html>Upgrade, costo: " + UPGRADECOST[upgrade.getFuelID()] + " <br> Carburante: " + player.getFuelMax() + " -> " + upgrade.getFuelUpgrade() + "</html>";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradeFuel);

                        String[] choiches = {"Potenzia", "Esci"};

                        remove(btnElementTwo);
                        btnElementOne.setText(choiches[0]);
                        btnElementThree.setText(choiches[1]);

                        interationStep = 2;
                    } else {//Livello massimo già sbloccato
                        message = "Hai già il MASSIMO livello del carbutante";

                        lblText.setText(message);
                        lblImage.setIcon(lblFuel);
                        
                        remove(btnElementOne);
                        remove(btnElementTwo);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);
                        btnElementThree.setText("Esci");
                        interationStep = 3;
                    }
                }

                case 2 -> {
                    //Seleziono di fare l'upgrade del carburante
                    //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                    if (!upgrade.fuelUpgrade()) {
                        message = "NON hai abbastanza monete";

                        lblText.setText(message);
                        lblImage.setIcon(lblNoCoins);

                        remove(btnElementOne);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);
                        interationStep = 3;
                    } else {
                        endInteraction();
                        recoveryAddSecondButton();
                        interactionUpgradeStation = false;
                    }
                }

                case 5 -> {
                    //Texture selezionata
                    selectedTextures = textureComboBox.getSelectedIndex();
                    remove(textureComboBox);
                    if (upgrade.isTextureUnlocked(selectedTextures)) { //Controllo se la texture è già sbloccata
                        gameplay.refreshTexturesPack(selectedTextures + 1);
                        gameplay.refreshGUI(player);

                        recoveryAddSecondButton();
                        endInteraction();
                        interactionUpgradeStation = false;
                    } else { //La texture non è disponibile
                        message = "<html>Texture " + (selectedTextures + 1) + " NON disponibile <br> Il costo è pari a: " + TEXTURECOST + " Monete <br> Vuoi comprarla?</html>";
                        lblText.setText(message);
                        add(btnElementOne, btnElementOneCell);//Sposto il pulsante nella prima cella
                        interationStep = 6;

                    }
                }
                case 6 -> {
                    //Decide di comprare la texture
                    if (upgrade.buyTexture()) {
                        player.unlockTexture(selectedTextures);
                        gameplay.refreshTexturesPack(selectedTextures + 1);
                        gameplay.refreshGUI(player);

                        recoveryAddSecondButton();
                        endInteraction();
                        interactionUpgradeStation = false;
                    } else {
                        message = "NON hai abbastanza monete";

                        lblText.setText(message);
                        lblImage.setIcon(lblNoCoins);

                        remove(btnElementOne);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);

                        interationStep = 3;//Interazione riservata per la rimozione
                    }
                }
            }
            //Seleziono di potenziare il carburante
                    }

    }//end method buttonOneHandler()

    private void buttonTwoHandler() {
        if (interactionGasStation) {//Seleziono di non fare carburante
            endInteraction();
            interactionGasStation = false;
        }

        if (interactionShop) {
            switch (interationStep) {
                case 1 -> {
                    //Seleziono i diamanti
                    String[] choiches = {"Converti", "Esci"};
                    message = "<html> Tasso di cambio " + Stone.VALUE + "  Pietre -> 1 Moneta <br> Quante pietre vuoi convertire in monete? </html>";
                    remove(btnElementOne);
                    spinner.setModel(modelDiamond);
                    add(spinner, btnElementOneCell);

                    lblText.setText(message);
                    lblImage.setIcon(lblDiamond);

                    btnElementTwo.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);

                    interationStep = 3;//interazione riservata per uscire
                }

                case 3 -> {
                    //Decido di convertire i diamanti
                    quantity = (int) spinner.getValue();
                    remove(spinner);
                    if (!inventory.detractDiamonds(quantity)) {
                        message = "NON hai abbastanza diamanti";
                        lblText.setText(message);
                        lblImage.setIcon(lblNoDiamond);
                        remove(spinner);
                        remove(btnElementTwo);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);
                    } else {
                        inventory.addMultipleCoins(quantity * Diamond.VALUE);
                        endInteraction();
                        recoveryFromRemovalThirdButton();
                        interactionShop = false;
                    }
                }

            }
        }

        if (interactionUpgradeStation) {
            switch (interationStep) {
                case 1 -> {
                    //Seleziono di potenziare la potenza
                    int powerUpgrade = upgrade.getPowerUpgrade();
                    if (powerUpgrade != -1) { //Controllo se NON sono al livello massimo
                        message = "<html> Upgrade, costo: " + UPGRADECOST[upgrade.getPowerID()] + " <br> Potenza: " + player.getPower() + " -> " + upgrade.getPowerUpgrade() + "</html>";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradePickaxe);

                        String[] choiches = {"Potenzia", "Esci"};

                        remove(btnElementOne);
                        add(btnElementTwo, btnElementOneCell);//Sposto il pulsante nella prima cella
                        btnElementTwo.setText(choiches[0]);
                        btnElementThree.setText(choiches[1]);

                        interationStep = 4;
                    } else {
                        message = "Hai già il MASSIMO livello della potenza";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradePickaxe);

                        remove(btnElementOne);
                        remove(btnElementTwo);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);
                        btnElementThree.setText("Esci");
                        interationStep = 3;//interazione riservata per uscire
                    }
                }

                case 4 -> {
                    //Seleziono di fare l'upgrade della potenza
                    //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                    if (!upgrade.powerUpgrade()) {
                        message = "NON hai abbastanza monete";

                        lblText.setText(message);
                        lblImage.setIcon(lblNoCoins);

                        remove(btnElementTwo);
                        remove(btnElementThree);
                        add(btnElementThree, btnElementTwoCell);

                        interationStep = 3;//interazione riservata per uscire
                    } else {
                        endInteraction();
                        remove(btnElementTwo);
                        remove(btnElementThree);
                        add(btnElementOne, btnElementOneCell);
                        add(btnElementTwo, btnElementTwoCell);
                        add(btnElementThree, btnElementThreeCell);
                        interactionUpgradeStation = false;
                    }
                }
            }
        }
    }//end method buttonTwoHandler()

    private void buttonThreeHandler() {
        if (interactionGasStation) {//Seleziono di uscire dalla gas station
            switch (interationStep) {
                case 1 -> {
                    //esco
                    endInteraction();
                    interactionGasStation = false;
                }
                case 2 -> {
                    //esco
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionGasStation = false;
                }
            }
        }

        if (interactionShop) {
            switch (interationStep) {
                case 1 -> {
                    //esco
                    endInteraction();
                    interactionShop = false;
                }

                case 2 -> {
                    //esco
                    remove(spinner);
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionShop = false;
                }

                case 3 -> {
                    //esco
                    remove(spinner);
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionShop = false;
                }
            }
        }

        if (interactionUpgradeStation) {
            switch (interationStep) {
                case 1 -> {
                    //Seleziono la categoria texture
                    message = "Seleziona la texture dei blocchi e giocatore";
                    String[] choiches = {"Seleziona", "Esci"};

                    lblText.setText(message);
                    lblImage.setIcon(lblTexture);

                    remove(btnElementTwo);
                    remove(btnElementOne);
                    add(textureComboBox, btnElementOneCell);
                    add(btnElementOne, btnElementTwoCell);

                    btnElementOne.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);
                    interationStep = 5;
                }

                case 2 -> {
                    //esco
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                }

                case 3 -> {
                    //esco
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                }

                case 4 -> {
                    //esco
                    remove(btnElementThree);
                    remove(btnElementTwo);
                    add(btnElementOne, btnElementOneCell);
                    add(btnElementTwo, btnElementTwoCell);
                    add(btnElementThree, btnElementThreeCell);
                    endInteraction();
                    interactionUpgradeStation = false;
                }

                case 5 -> {
                    //esco
                    remove(textureComboBox);
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                }

                case 6 -> {
                    //esco
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                }
            }
        }

        if (interactionNoFuel) {//Non si ha più carburante
            recoveryFromRemovalThirdButton();
            interactionNoFuel = false;

            //Detraggo i diamanti
            if (inventory.detractDiamonds(MULTIPLIER_ELEMENTS_UPGRADE)) {
                //Se si ha il diamante il gioco riprende a funzionare
                player.setFuel(player.getFuelMax());
                gameplay.playGame();
            } else {//Diamanti non sufficienti
                //Ripristino il gioco
                gameplay.resetGame();
            }
            endInteraction();
        }

        if (interactionGameOver) {
            recoveryFromRemovalThirdButton();
            endInteraction();
            interactionGameOver = false;

            //Controllo se non ha diamanti
            if (!inventory.detractDiamonds(MULTIPLIER_ELEMENTS_UPGRADE)) {
                //Ripristino il gioco
                gameplay.resetGame();
            }

            //Aggiorno il topPanel con su scritto i diamanti rimanenti
            gameplay.refreshTopPanel();
        }
        
        if (error){
            System.exit(0);
        }

    }//end method buttonThreeHandler()

    private void endInteraction() {
        setAllButtonsVisible();
        gui.escapeVisibleWindowInteraction();
        interationStep = 1;
    }

    //Mi permette di capire quale interazione è richiesta
    private void action(String nameInteraction) {
        if (nameInteraction.equals(GAS_STATION)) {
            gasStationAction();
        }

        if (nameInteraction.equals(SHOP)) {
            shopAction();
        }

        if (nameInteraction.equals(UPGRADE_STATION)) {
            upgradeStationAction();
        }

        if (nameInteraction.equals(GAME_OVER)) {
            gameOverAction();
        }

        if (nameInteraction.equals(NO_FUEL)) {
            noFuelAction();
        }

    }//end method action()

    private void recoveryAddSecondButton() {
        remove(btnElementOne);
        remove(btnElementThree);
        add(btnElementOne, btnElementOneCell);
        add(btnElementTwo, btnElementTwoCell);
        add(btnElementThree, btnElementThreeCell);
    }//end method recoveryAddSecondButton()
    
    private void setAllButtonsVisible() {
        remove(btnElementOne);
        remove(btnElementTwo);
        remove(btnElementThree);
        add(btnElementOne, btnElementOneCell);
        add(btnElementTwo, btnElementTwoCell);
        add(btnElementThree, btnElementThreeCell);
    }

    private void recoveryFromRemovalThirdButton() {
        remove(btnElementThree);
        add(btnElementOne, btnElementOneCell);
        add(btnElementTwo, btnElementTwoCell);
        add(btnElementThree, btnElementThreeCell);
    }//end method recoveryFromRemovalThirdButton()

    //Metodo richiamato quando non si ha più il carburante
    private void noFuelAction() {
        interactionNoFuel = true;
        if (fastMode) {
            message = "<html> Carburante finito <br> Verranno sottratti " + MULTIPLIER_ELEMENTS_UPGRADE + " <br>diamanti per tornare in vita </html>";
        } else {
            message = "<html> Carburante finito <br> Verrà sottratto 1 diamante <br>per continuare a giocare</html>";
        }

        String[] choiches = {"Esci"};

        lblText.setText(message);
        lblImage.setIcon(lblNoFuel);

        remove(btnElementOne);
        remove(btnElementTwo);
        btnElementThree.setText(choiches[0]);
        interationStep = 1;
    }//end method noFuelAction()

    private void gameOverAction() {
        interactionGameOver = true;
        if (fastMode) {
            message = "<html> Sei stato colpito dal raggio della bomba <br> Verranno sottratti " + MULTIPLIER_ELEMENTS_UPGRADE + " diamanti <br>per tornare in vita </html>";
        } else {
            message = "<html> Sei stato colpito dal raggio della bomba <br> Verrà sottratto 1 diamante <br>per continuare in vita</html>";
        }

        String[] choiches = {"Esci"};

        lblText.setText(message);
        lblImage.setIcon(lblGameOver);

        remove(btnElementOne);
        remove(btnElementTwo);
        remove(btnElementThree);
        add(btnElementThree, btnElementTwoCell);
        btnElementThree.setText(choiches[0]);
        interationStep = 1;
    }//end method gameOverAction()
    
    public void error(String errorMessage){
        String[] choiches = {"Esci"};

        error = true;
        
        lblText.setText("<html>Si è verificato un errore <br>" + errorMessage +".<br>Si prega di contattare gli sviluppatori.</html>");
        lblImage.setIcon(lblError);

        remove(btnElementOne);
        remove(btnElementTwo);
        remove(btnElementThree);
        add(btnElementThree, btnElementTwoCell);
        btnElementThree.setText(choiches[0]);
        interationStep = 1;
    }
}//end class
