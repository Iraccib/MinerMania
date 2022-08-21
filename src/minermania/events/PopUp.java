package minermania.events;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import minermania.Gameplay;
import minermania.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.player.Upgrade;
import minermania.json.WriteJSON;
import minermania.placeables.elements.Diamond;
import minermania.placeables.elements.Stone;
import static minermania.player.Upgrade.UPGRADECOST;
import static minermania.events.KeyboardEvents.FUELCOST;

public class PopUp {

    public static final String[] CHOICESTEXTURE = {"1", "2", "3", "4", "5", "6"};
    
    public static final String ICONSPATH = "./src/minermania/graphics/textures/icons/";

    public static final Object[] CHOICHES = {"Si", "No"};
    private String message;
    private String title;
    private Gameplay gameplay;
    private Matrix matrix;
    private Inventory inventory;
    private Player player;

    public PopUp() {
        //Modifica Look-And-Feel
        try {
            //UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
            //UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            Logger.getLogger(PopUp.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
    }//End method setAttributi()

    public int showPopUp(String message, String title, int type, Icon icon, Object choices[], Object defaultChoice) {
        return JOptionPane.showOptionDialog(null, message, title, type, JOptionPane.QUESTION_MESSAGE, icon, choices, defaultChoice);
    }

    public void showPopUpErrorMessage(String message, String title, Icon icon) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE, icon);
    }

    public ImageIcon setIconPopUp(String path) {
        return new ImageIcon(ICONSPATH + path);
    }

    public int showPopUpStoneInsertValue(Icon icona) {
        Object message = "Tasso di cambio " + Stone.VALUE + "  Pietre -> 1 Moneta \n Quante pietre vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

    public int showPopUpDiamondsInsertValue(Icon icona) {
        Object message = "Tasso di cambio 1 Diamante -> " + Diamond.VALUE + " Monete \n Quanti diamanti vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

    public int showPopUpTextures(Icon icona) {
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, "Seleziona la texture dei blocchi", "Upgrade Station", JOptionPane.QUESTION_MESSAGE, icona, CHOICESTEXTURE, CHOICESTEXTURE[0]));
    }
    
    public void showPopUpDead(String message, String title, String pathIcon) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE, setIconPopUp(pathIcon));
    }//end method showPopUpMorte()

    public void gasStationAction() {
        message = "Vuoi fare rifornimento? \n Costo: 5 monete";
        title = "Gas Station";
        int fuel = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("fuelTank.png"), CHOICHES, CHOICHES[0]);
        if (fuel == 0) {
            if (!inventory.detractCoins(FUELCOST)) {
                message = "Monete NON sufficienti";
                showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
            } else {
                player.setFuel(player.getFuelMax());
            }
        }
    }//end method interazioneGasStation()

    public void shopAction() {
        Object[] elements = {"Pietre", "Diamanti", "Esci"};
        message = "Decidi cosa convertire in oro";
        title = "Shop";

        int elementSelected = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("coins.png"), elements, elements[0]);
        if (elementSelected == 0) {//Pietre selezionate
            int quantity = showPopUpStoneInsertValue(setIconPopUp("stone.png"));
            if (!inventory.detractStones(quantity)) {
                message = "NON hai abbastanza pietre";
                showPopUpErrorMessage(message, title, setIconPopUp("noStone.png"));
            } else {
                inventory.addMultipleCoins(quantity / Stone.VALUE);
            }
        } else if (elementSelected == 1) {//Diamanti selezionati
            int quantity = showPopUpDiamondsInsertValue(setIconPopUp("diamond.png"));
            if (!inventory.detractDiamonds(quantity)) {
                message = "NON hai abbastanza diamanti";
                showPopUpErrorMessage(message, title, setIconPopUp("noDiamond.png"));
            } else {
                inventory.addMultipleCoins(quantity * Diamond.VALUE);
            }
        }
    }//end method interazioneShop()

    public void upgradeStationAction() {
        Object[] upgradeType = {"Carburante", "Potenza", "Texture"};
        message = "Quale upgrade vuoi fare?";
        title = "Upgrade Station";
        int selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("levelUp.png"), upgradeType, upgradeType[0]);

        Upgrade upgrade = new Upgrade(player, inventory);
        switch (selectedUpgrade) {
            case 0: //Upgrade "Carburante"
                //Ottengo il valore del prossimo upgrade del carburante
                int fuelUpgrade = upgrade.getFuelUpgrade();
                if (fuelUpgrade != -1) { //Controllo se NON sono al livello massimo
                    message = "Upgrade, costo: " + UPGRADECOST[upgrade.getFuelID()] + " \n Carburante: " + player.getFuelMax() + " -> " + upgrade.getFuelUpgrade();
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("upgradeFuelTank.png"), CHOICHES, CHOICHES[0]);
                    //Seleziona di potenziare il carburante
                    if (selectedUpgrade == 0) {
                        //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                        if (!upgrade.fuelUpgrade()) {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
                        }
                    }
                } else {
                    message = "Hai già il MASSIMO livello del carbutante";
                    showPopUpErrorMessage(message, title, setIconPopUp("fuelTank.png"));
                }
                break;//End case 0 (Potenziamento carburante)

            case 1: //Upgrade "Potenza"
                int powerUpgrade = upgrade.getPowerStatus();
                if (powerUpgrade != -1) {
                    message = "Upgrade, costo: " + UPGRADECOST[upgrade.getPowerID()] + " \n Potenza: " + player.getPower() + " -> " + upgrade.getPowerStatus();
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("upgradePickaxe.png"), CHOICHES, CHOICHES[0]);
                    if (selectedUpgrade == 0) {
                        if (!upgrade.powerUpgrade()) {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
                        }
                    }
                } else {
                    message = "Hai già il MASSIMO livello della potenza";
                    showPopUpErrorMessage(message, title, setIconPopUp("fuelTank.png"));
                }
                break; //End case 1 (Potenziamento potenza)

            case 2://Upgrade "Texture"
                int selectedTextures = showPopUpTextures(setIconPopUp("texture.png")) - 1;
                //Controllo se è disponibile la texture selezionata
                if (upgrade.isTextureUnlocked(selectedTextures)) {
                    gameplay.refreshTexturesPack(selectedTextures + 1);
                    gameplay.refreshGUI(matrix, player);
                } else { //La texture non è disponibile
                    message = "Texture NON disponibile \n Il costo è pari a: 20 Monete \n Vuoi comprarla?";
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("texture.png"), CHOICHES, CHOICHES[0]);
                    //Controllo se vuole comprare la texture
                    if (selectedUpgrade == 0) {
                        if (upgrade.buyTexture()) {
                            player.unlockTexture(selectedTextures);
                            gameplay.refreshTexturesPack(selectedTextures + 1);
                            gameplay.refreshGUI(matrix, player);
                        } else {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
                        }
                    }
                }
                break;//End case 2 (Acquisto texture)
        }
    }//End method interazioneUpgradeStation()

    public void ESCPressed() {
        message = "Vuoi salvare il gioco?";
        title = "MinerMania";
        int saveGame = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("savedGame.png"), CHOICHES, CHOICHES[0]);
        //Controllo se l'utente ha scelto di salvare il gioco
        if (saveGame == 0) {//L'utente ha selezionato di voler salvare il gioco
            try {
                new WriteJSON().writeFile(matrix, inventory, player);
            } catch (IOException ex) {
                message = "Errore nel salvataggio del gioco";
                showPopUpErrorMessage(message, title, setIconPopUp("noSavedGame.png"));
            }
        }
        message = "Vuoi chiudere il gioco?";
        int closeGame = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("closeGame.png"), CHOICHES, CHOICHES[0]);
        //Controllo se l'utente ha scelto di chiudere il gioco
        if (closeGame == 0) {//L'utente ha selezionato di voler chiudere il gioco
            //Chiudio il gioco
            System.exit(0);
        }
    }//end method interazioneESC()

}//end class
