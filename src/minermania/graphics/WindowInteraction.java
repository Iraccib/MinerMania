package minermania.graphics;

import java.awt.GridLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import minermania.Gameplay;
import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;
import static minermania.graphics.Homepage.fastMode;
import minermania.placeables.elements.Diamond;
import minermania.placeables.elements.Stone;
import minermania.player.Inventory;
import minermania.player.Player;
import minermania.player.Upgrade;
import static minermania.player.Upgrade.FUELCOST;
import static minermania.player.Upgrade.TEXTURECOST;
import static minermania.player.Upgrade.UPGRADECOST;

public class WindowInteraction extends JPanel {

    //public static String[] CHOICHES = {"Si", "No","Esci"};
    private Object[] elements = {"Pietre", "Diamanti", "Esci"};
    public static final String ICONSPATH = "./src/minermania/graphics/textures/icons/";

    public static final String GAS_STATION = "Gas Station";
    public static final String SHOP = "Shop";
    public static final String UPGRADE_STATION = "Upgrade Station";
    public static final String GAME_OVER = "Game Over";
    public static final String NO_FUEL = "No Fuel";

    private Gameplay gameplay;
    private Inventory inventory;
    private Player player;

    private JPanel jPanelWindow = new JPanel(new GridLayout(0, 1, 20, 10));
    private JPanel jPanelText = new JPanel(new GridLayout(0, 2, 10, 10));
    private JPanel jPanelSpinner = new JPanel(new GridLayout(0, 1, 10, 10));
    private JPanel jPanelButtons = new JPanel(new GridLayout(0, 3, 20, 10));

    private JLabel lblText = new JLabel();
    private JLabel lblImage = new JLabel();

    private static final ImageIcon lblNoCoins = new ImageIcon(ICONSPATH + "noCoins.png");
    private static final ImageIcon lblFuel = new ImageIcon(ICONSPATH + "fuelTank.png");
    private static final ImageIcon lblNoFuel = new ImageIcon(ICONSPATH + "noFuelTank.png");
    private static final ImageIcon lblCoins = new ImageIcon(ICONSPATH + "coins.png");
    private static final ImageIcon lblStone = new ImageIcon(ICONSPATH + "stone.png");
    private static final ImageIcon lblNoStone = new ImageIcon(ICONSPATH + "noStone.png");
    private static final ImageIcon lblDiamond = new ImageIcon(ICONSPATH + "diamond.png");
    private static final ImageIcon lblNoDiamond = new ImageIcon(ICONSPATH + "noDiamond.png");
    private static final ImageIcon lblLevelUp = new ImageIcon(ICONSPATH + "levelUp.png");
    private static final ImageIcon lblUpgradeFuel = new ImageIcon(ICONSPATH + "upgradeFuelTank.png");
    private static final ImageIcon lblUpgradePickaxe = new ImageIcon(ICONSPATH + "upgradePickaxe.png");
    private static final ImageIcon lblTexture = new ImageIcon(ICONSPATH + "texture.png");
    private static final ImageIcon lblGameOver = new ImageIcon(ICONSPATH + "gameOver.png");

    private JButton[] btnElements;
    private JButton btnElementOne = new JButton();
    private JButton btnElementTwo = new JButton();
    private JButton btnElementThree = new JButton();

    private String message;
    private String title;
    private final MainGUI gui;

    private boolean interactionGasStation = false;
    private boolean interactionShop = false;
    private boolean interactionUpgradeStation = false;
    private boolean interactionNoFuel = false;
    private boolean interactionGameOver = false;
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

    String[] textureList = {"1", "2", "3", "4", "5", "6"};
    JComboBox otherComboBox = new JComboBox(textureList);
    JComboBox textureComboBox = new JComboBox(otherComboBox.getModel());

    public WindowInteraction(MainGUI gui) {
        /*
        //Inizializzo i pulsanti e li aggiungo al JPanel
        for (int i = 0; i < elements.length; i++) {
            btnElements[i] = new JButton();
            jPanelButtons.add(btnElements[i]);
            btnElements[i].addActionListener(e -> buttonHandler());
        }*/
        textureComboBox.setSelectedIndex(1);
        textureComboBox.setEditable(true);
        textureComboBox.setFocusable(false);

        this.gui = gui;

        jPanelButtons.add(btnElementOne);
        jPanelButtons.add(btnElementTwo);
        jPanelButtons.add(btnElementThree);

        btnElementOne.addActionListener(e -> buttonOneHandler());
        btnElementTwo.addActionListener(e -> buttonTwoHandler());
        btnElementThree.addActionListener(e -> buttonThreeHandler());

        jPanelText.add(lblText);
        jPanelText.add(lblImage);

        //jPanelSpinner.add(spinner);
        jPanelWindow.add(jPanelText);
        jPanelWindow.add(jPanelButtons);
        add(jPanelWindow);
    }//end constructor
    
    public void setUpgrade(Gameplay gameplay){
        upgrade = new Upgrade(gameplay.getPlayer(), gameplay.getInventory());
    }

    //Metodo che gestisce l'interazione con la Gas Station
    public void gasStationAction() {
        String[] choiches = {"Si", "No", "Esci"};

        message = "<html> Vuoi fare rifornimento? <br> Costo: " + FUELCOST + " monete </html>";
        title = "Gas Station";

        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        btnElementThree.setText(choiches[2]);

        lblText.setText(message);
        lblImage.setIcon(lblFuel);
        interactionGasStation = true;

    }

    //Metodo che gestisce l'interazione con lo shop
    public void shopAction() {
        String[] choiches = {"Pietre", "Diamanti", "Esci"};
        message = "Decidi cosa convertire in oro";

        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        btnElementThree.setText(choiches[2]);

        lblText.setText(message);
        lblImage.setIcon(lblCoins);
        interactionShop = true;
    }

    //Metodo che gestisce l'interazione con l'Upgrade Station
    public void upgradeStationAction() {
        String[] choiches = {"Carburante", "Potenza", "Texture"};
        message = "Quale upgrade vuoi fare?";

        btnElementOne.setText(choiches[0]);
        btnElementTwo.setText(choiches[1]);
        btnElementThree.setText(choiches[2]);

        lblText.setText(message);
        lblImage.setIcon(lblLevelUp);

        interactionUpgradeStation = true;
    }

    //Metodo chiamato quando si fa un interazione con una struttura
    public void setVisibleWindow(Gameplay gameplay, String nameStructure) {
        setGameplay(gameplay);
        jPanelWindow.setVisible(true);
        action(nameStructure);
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

                jPanelButtons.remove(btnElementOne);
                jPanelButtons.remove(btnElementTwo);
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
                case 1://Seleziono la pietra
                    String[] choiches = {"Converti", "Esci"};
                    message = "<html> Tasso di cambio " + Stone.VALUE + "  Pietre -> 1 Moneta <br> Quante pietre vuoi convertire in monete? </html>";
                    jPanelButtons.remove(btnElementTwo);

                    spinner.setModel(modelStone);
                    jPanelButtons.add(spinner, 0);

                    lblText.setText(message);
                    lblImage.setIcon(lblStone);

                    btnElementOne.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);
                    interationStep = 2;
                    break;

                case 2: //Decido di convertire le pietre
                    quantity = (int) spinner.getValue();
                    jPanelButtons.remove(spinner);
                    if (!inventory.detractStones(quantity)) {
                        message = "NON hai abbastanza pietre";
                        lblText.setText(message);
                        lblImage.setIcon(lblNoStone);
                        jPanelButtons.remove(spinner);
                        jPanelButtons.remove(btnElementOne);
                    } else {
                        inventory.addMultipleCoins(quantity / Stone.VALUE);
                        endInteraction();
                        recoveryFromRemovalThirdButton();
                        interactionShop = false;
                    }

                    break;

            }
        }

        if (interactionUpgradeStation) {//Seleziono Upgrade Station

            switch (interationStep) {//Seleziono di potenziare il carburante
                case 1:
                    //Ottengo il valore del prossimo upgrade del carburante
                    int fuelUpgrade = upgrade.getFuelUpgrade();
                    if (fuelUpgrade != -1) { //Controllo se NON sono al livello massimo
                        message = "<html>Upgrade, costo: " + UPGRADECOST[upgrade.getFuelID()] + " <br> Carburante: " + player.getFuelMax() + " -> " + upgrade.getFuelUpgrade() + "</html>";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradeFuel);

                        String[] choiches = {"Potenzia", "Esci"};

                        jPanelButtons.remove(btnElementTwo);
                        btnElementOne.setText(choiches[0]);
                        btnElementThree.setText(choiches[1]);

                        interationStep = 2;
                    } else {//Livello massimo già sbloccato
                        message = "Hai già il MASSIMO livello del carbutante";

                        lblText.setText(message);
                        lblImage.setIcon(lblFuel);

                        jPanelButtons.remove(btnElementOne);
                        interationStep = 3;
                    }

                    break;

                case 2: //Seleziono di fare l'upgrade del carburante
                    //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                    if (!upgrade.fuelUpgrade()) {
                        message = "NON hai abbastanza monete";

                        lblText.setText(message);
                        lblImage.setIcon(lblNoCoins);

                        jPanelButtons.remove(btnElementOne);

                        interationStep = 3;
                    } else {
                        endInteraction();
                        recoveryAddSecondButton();
                        interactionUpgradeStation = false;
                    }
                    break;

                case 5://Texture selezionata
                    selectedTextures = textureComboBox.getSelectedIndex();
                    jPanelButtons.remove(textureComboBox);
                    if (upgrade.isTextureUnlocked(selectedTextures)) { //Controllo se la texture è già sbloccata
                        gameplay.refreshTexturesPack(selectedTextures + 1);
                        gameplay.refreshGUI(player);

                        recoveryAddSecondButton();
                        endInteraction();
                        interactionUpgradeStation = false;
                    } else { //La texture non è disponibile
                        message = "<html>Texture " + (selectedTextures + 1) + " NON disponibile <br> Il costo è pari a: "+ TEXTURECOST +" Monete <br> Vuoi comprarla?</html>";
                        lblText.setText(message);
                        interationStep = 6;

                    }

                    break;
                case 6://Decide di comprare la texture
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

                        jPanelButtons.remove(btnElementOne);

                        interationStep = 3;//Interazione riservata per la rimozione
                    }
                    break;
            }
        }

    }//end method buttonOneHandler()

    private void buttonTwoHandler() {
        if (interactionGasStation) {//Seleziono di non fare carburante
            endInteraction();
            interactionGasStation = false;
        }

        if (interactionShop) {
            switch (interationStep) {
                case 1://Seleziono i diamanti
                    String[] choiches = {"Converti", "Esci"};
                    message = "<html> Tasso di cambio " + Stone.VALUE + "  Pietre -> 1 Moneta <br> Quante pietre vuoi convertire in monete? </html>";
                    jPanelButtons.remove(btnElementOne);
                    spinner.setModel(modelDiamond);
                    jPanelButtons.add(spinner, 0);

                    lblText.setText(message);
                    lblImage.setIcon(lblDiamond);

                    btnElementTwo.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);

                    interationStep = 3;//interazione riservata per uscire
                    break;

                case 3://Decido di convertire i diamanti
                    quantity = (int) spinner.getValue();
                    jPanelButtons.remove(spinner);
                    if (!inventory.detractDiamonds(quantity)) {
                        message = "NON hai abbastanza diamanti";
                        lblText.setText(message);
                        lblImage.setIcon(lblNoDiamond);
                        jPanelButtons.remove(spinner);
                        jPanelButtons.remove(btnElementTwo);
                    } else {
                        inventory.addMultipleCoins(quantity * Diamond.VALUE);
                        endInteraction();
                        recoveryFromRemovalThirdButton();
                        interactionShop = false;
                    }
                    break;

            }
        }

        if (interactionUpgradeStation) {
            switch (interationStep) {
                case 1://Seleziono di potenziare la potenza
                    int powerUpgrade = upgrade.getPowerUpgrade();
                    if (powerUpgrade != -1) { //Controllo se NON sono al livello massimo
                        message = "<html> Upgrade, costo: " + UPGRADECOST[upgrade.getPowerID()] + " <br> Potenza: " + player.getPower() + " -> " + upgrade.getPowerUpgrade() + "</html>";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradePickaxe);

                        String[] choiches = {"Potenzia", "Esci"};

                        jPanelButtons.remove(btnElementOne);
                        btnElementOne.setText(choiches[0]);
                        btnElementThree.setText(choiches[1]);

                        interationStep = 4;
                    } else {
                        message = "Hai già il MASSIMO livello della potenza";

                        lblText.setText(message);
                        lblImage.setIcon(lblUpgradePickaxe);

                        jPanelButtons.remove(btnElementTwo);
                        interationStep = 3;//interazione riservata per uscire
                    }
                    break;

                case 4: //Seleziono di fare l'upgrade della potenza
                    //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                    if (!upgrade.powerUpgrade()) {
                        message = "NON hai abbastanza monete";

                        lblText.setText(message);
                        lblImage.setIcon(lblNoCoins);

                        jPanelButtons.remove(btnElementTwo);

                        interationStep = 3;//interazione riservata per uscire
                    } else {
                        endInteraction();
                        jPanelButtons.remove(btnElementTwo);
                        jPanelButtons.remove(btnElementThree);
                        jPanelButtons.add(btnElementOne);
                        jPanelButtons.add(btnElementTwo);
                        jPanelButtons.add(btnElementThree);
                        interactionUpgradeStation = false;
                    }
                    break;
            }
        }
    }//end method buttonTwoHandler()

    private void buttonThreeHandler() {
        if (interactionGasStation) {//Seleziono di uscire dalla gas station
            switch (interationStep) {
                case 1://esco
                    endInteraction();
                    interactionGasStation = false;
                    break;
                case 2://esco
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionGasStation = false;
                    break;
            }
        }

        if (interactionShop) {
            switch (interationStep) {
                case 1://esco
                    endInteraction();
                    interactionShop = false;
                    break;

                case 2://esco
                    jPanelButtons.remove(spinner);
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionShop = false;
                    break;

                case 3://esco
                    jPanelButtons.remove(spinner);
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionShop = false;
                    break;
            }
        }

        if (interactionUpgradeStation) {
            switch (interationStep) {
                case 1://Seleziono la categoria texture
                    message = "Seleziona la texture dei blocchi e giocatore";
                    String[] choiches = {"Seleziona", "Esci"};

                    lblText.setText(message);
                    lblImage.setIcon(lblTexture);

                    jPanelButtons.remove(btnElementTwo);
                    jPanelButtons.add(textureComboBox, 0);

                    btnElementOne.setText(choiches[0]);
                    btnElementThree.setText(choiches[1]);
                    interationStep = 5;
                    break;

                case 2://esco
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                    break;

                case 3://esco
                    recoveryFromRemovalThirdButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                    break;

                case 4://esco
                    jPanelButtons.remove(btnElementThree);
                    jPanelButtons.remove(btnElementTwo);
                    jPanelButtons.add(btnElementOne);
                    jPanelButtons.add(btnElementTwo);
                    jPanelButtons.add(btnElementThree);
                    endInteraction();
                    interactionUpgradeStation = false;
                    break;

                case 5://esco
                    jPanelButtons.remove(textureComboBox);
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                    break;

                case 6://esco
                    recoveryAddSecondButton();
                    endInteraction();
                    interactionUpgradeStation = false;
                    break;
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

    }//end method buttonThreeHandler()

    private void endInteraction() {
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
        jPanelButtons.remove(btnElementThree);
        jPanelButtons.add(btnElementTwo);
        jPanelButtons.add(btnElementThree);
    }//end method recoveryAddSecondButton()

    private void recoveryFromRemovalThirdButton() {
        jPanelButtons.remove(btnElementThree);
        jPanelButtons.add(btnElementOne);
        jPanelButtons.add(btnElementTwo);
        jPanelButtons.add(btnElementThree);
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

        jPanelButtons.remove(btnElementOne);
        jPanelButtons.remove(btnElementTwo);
        btnElementThree.setText(choiches[0]);
        interationStep = 1;
    }//end method noFuelAction()

    private void gameOverAction() {
        interactionGameOver = true;
        if (fastMode) {
            message = "<html> Sei stato colpito dal raggio della bomba <br> Verranno sottratti" + MULTIPLIER_ELEMENTS_UPGRADE + " <br> diamanti per tornare in vita </html>";
        } else {
            message = "<html> Sei stato colpito dal raggio della bomba <br> Verrà sottratto 1 diamante <br>per continuare in vita</html>";
        }

        String[] choiches = {"Esci"};

        lblText.setText(message);
        lblImage.setIcon(lblGameOver);

        jPanelButtons.remove(btnElementOne);
        jPanelButtons.remove(btnElementTwo);
        btnElementThree.setText(choiches[0]);
        interationStep = 1;
    }//end method gameOverAction()
}//end class
