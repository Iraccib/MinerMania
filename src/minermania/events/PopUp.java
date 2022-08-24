package minermania.events;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import minermania.Gameplay;
import minermania.player.*;
import minermania.placeables.elements.*;
import static minermania.player.Upgrade.UPGRADECOST;
import static minermania.events.KeyboardEvents.FUELCOST;

public class PopUp {

    //Attributi:
    //Scelte di default usate
    public static final String[] CHOICESTEXTURE = {"1", "2", "3", "4", "5", "6"};
    public static final Object[] CHOICHES = {"Si", "No"};

    public static final String ICONSPATH = "./src/minermania/graphics/textures/icons/";

    private String message;
    private String title;
    private Gameplay gameplay;
    private Inventory inventory;
    private Player player;

    //Metodi:
    public PopUp() {
        //Modifica Look-And-Feel
        try {
            //UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
            //UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            new PopUp().showPopUpException("Si è verificato un errore nella gestione dei PopUp.\nSi prega di contattare gli sviluppatori");
        }
    }//end constructor

    //Salvo gli attributi
    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
    }//end method setGameplay()

    //Restituisce un ImageIcon ricavata dal path passato
    public ImageIcon setIconPopUp(String path) {
        return new ImageIcon(ICONSPATH + path);
    }

    public int showPopUp(String message, String title, int type, Icon icon, Object choices[], Object defaultChoice) {
        return JOptionPane.showOptionDialog(null, message, title, type, JOptionPane.QUESTION_MESSAGE, icon, choices, defaultChoice);
    }

    public void showPopUpErrorMessage(String message, String title, Icon icon) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE, icon);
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
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, "Seleziona la texture dei blocchi e giocatore", "Upgrade Station", JOptionPane.QUESTION_MESSAGE, icona, CHOICESTEXTURE, CHOICESTEXTURE[0]));
    }

    public void showPopUpDead(String message, String title, String pathIcon) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE, setIconPopUp(pathIcon));
    }//end method showPopUpDead()
    
    public void showPopUpException(String message) {
        JOptionPane.showMessageDialog(null, message, "ERROR", JOptionPane.ERROR_MESSAGE, setIconPopUp("error.png"));
    }//end method showPopUpDead()

    //Metodo che gestisce l'interazione con la Gas Station
    public void gasStationAction() {
        message = "Vuoi fare rifornimento? \n Costo: 5 monete";
        title = "Gas Station";
        int fuel = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("fuelTank.png"), CHOICHES, CHOICHES[0]);
        //Controllo se ha scelto di fare rifornimento (Si = 0, No = 1)
        if (fuel == 0) {
            //Detraggo i coins necessari
            if (!inventory.detractCoins(FUELCOST)) {
                message = "Monete NON sufficienti";
                showPopUpErrorMessage(message, title, setIconPopUp("noCoins.png"));
            } else {
                //Faccio rifornimento al massimo
                player.setFuel(player.getFuelMax());
            }
        }
    }//end method gasStationAction()

    //Metodo che gestisce l'interazione con lo shop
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
                System.out.println("Quantity " + quantity + ", diamdond " + Diamond.VALUE + ", il tutto " + quantity * Diamond.VALUE);
                inventory.addMultipleCoins(quantity * Diamond.VALUE);
            }
        }
    }//end method shopAction()

    //Metodo che gestisce l'interazione con l'Upgrade Station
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
                            showPopUpErrorMessage(message, title, setIconPopUp("noCoins.png"));
                        }
                    }
                } else {
                    message = "Hai già il MASSIMO livello del carbutante";
                    showPopUpErrorMessage(message, title, setIconPopUp("fuelTank.png"));
                }
                break;//end case 0 (Potenziamento carburante)

            case 1: //Upgrade "Potenza"
                int powerUpgrade = upgrade.getPowerUpgrade();
                if (powerUpgrade != -1) { //Controllo se NON sono al livello massimo
                    message = "Upgrade, costo: " + UPGRADECOST[upgrade.getPowerID()] + " \n Potenza: " + player.getPower() + " -> " + upgrade.getPowerUpgrade();
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("upgradePickaxe.png"), CHOICHES, CHOICHES[0]);
                    if (selectedUpgrade == 0) {
                        if (!upgrade.powerUpgrade()) {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noCoins.png"));
                        }
                    }
                } else {
                    message = "Hai già il MASSIMO livello della potenza";
                    showPopUpErrorMessage(message, title, setIconPopUp("fuelTank.png"));
                }
                break; //end case 1 (Potenziamento potenza)

            case 2://Upgrade "Texture"
                int selectedTextures = showPopUpTextures(setIconPopUp("texture.png")) - 1;
                //Controllo se è disponibile la texture selezionata
                if (upgrade.isTextureUnlocked(selectedTextures)) { //Controllo se la texture è già sbloccata
                    gameplay.refreshTexturesPack(selectedTextures + 1);
                    gameplay.refreshGUI(player);
                } else { //La texture non è disponibile
                    message = "Texture NON disponibile \n Il costo è pari a: 20 Monete \n Vuoi comprarla?";
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("texture.png"), CHOICHES, CHOICHES[0]);
                    //Controllo se vuole comprare la texture (Su = 0, No = 1)
                    if (selectedUpgrade == 0) { 
                        if (upgrade.buyTexture()) {
                            player.unlockTexture(selectedTextures);
                            gameplay.refreshTexturesPack(selectedTextures + 1);
                            gameplay.refreshGUI(player);
                        } else {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noCoins.png"));
                        }
                    }
                }
                break;//end case 2 (Acquisto texture)
        }//end switch
    }//end method interazioneUpgradeStation()

}//end class
