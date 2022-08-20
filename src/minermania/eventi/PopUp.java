package minermania.eventi;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import minermania.Gameplay;
import static minermania.eventi.EventoTastiera.COSTORIFORNIMENTO;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.giocatore.Upgrade;
import static minermania.giocatore.Upgrade.COSTOUPGRADE;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.elementi.Diamante;
import minermania.oggettiPosizionabili.elementi.Pietra;

public class PopUp {

    public static final String[] CHOICESTEXTURE = {"1", "2", "3", "4", "5", "6"};

    public static final Object[] SCELTE = {"Si", "No"};
    private String message;
    private String title;
    private Gameplay gameplay;
    private Matrice matrice;
    private Inventario inventario;
    private Giocatore giocatore;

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

    public void setAttributi(Gameplay gameplay) {
        this.gameplay = gameplay;
        matrice = gameplay.getMatrice();
        inventario = gameplay.getInventario();
        giocatore = gameplay.getGiocatore();
    }//End method setAttributi()

    public int showPopUp(String message, String titolo, int tipologia, Icon icon, Object choices[], Object defaultChoice) {
        return JOptionPane.showOptionDialog(null, message, titolo, tipologia, JOptionPane.QUESTION_MESSAGE, icon, choices, defaultChoice);
    }

    public void showPopUpErrorMessage(String message, String titolo, Icon icon) {
        JOptionPane.showMessageDialog(null, message, titolo, JOptionPane.ERROR_MESSAGE, icon);
    }

    public ImageIcon setIconPopUp(String path) {
        return new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/" + path));
    }

    public int showPopUpPietreInsertValue(Icon icona) {
        Object message = "Tasso di cambio " + Pietra.VALORE + "  Pietre -> 1 Moneta \n Quante pietre vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

    public int showPopUpDiamantiInsertValue(Icon icona) {
        Object message = "Tasso di cambio 1 Diamante -> " + Diamante.VALORE + " Monete \n Quanti diamanti vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

    public int showPopUpTexture(Icon icona) {
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, "Seleziona la texture dei blocchi", "Upgrade Station", JOptionPane.QUESTION_MESSAGE, icona, CHOICESTEXTURE, CHOICESTEXTURE[0]));
    }
    
    public void showPopUpMorte(String message, String titolo, String pathIcon) {
        JOptionPane.showMessageDialog(null, message, titolo, JOptionPane.ERROR_MESSAGE, setIconPopUp(pathIcon));
    }//end method showPopUpMorte()

    public void interazioneGasStation() {
        message = "Vuoi fare rifornimento? \n Costo: 5 monete";
        title = "Gas Station";
        int rifornimento = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("fuelTank.png"), SCELTE, SCELTE[0]);
        if (rifornimento == 0) {
            if (!inventario.detractMonete(COSTORIFORNIMENTO)) {
                message = "Monete NON sufficienti";
                showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
            } else {
                giocatore.setCarburante(giocatore.getCarburanteMax());
            }
        }
    }//end method interazioneGasStation()

    public void interazioneShop() {
        Object[] elementiDaConvertire = {"Pietre", "Diamanti", "Esci"};
        message = "Decidi cosa convertire in oro";
        title = "Shop";

        int conversione = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("wallet.png"), elementiDaConvertire, elementiDaConvertire[0]);
        if (conversione == 0) {//Pietre selezionate
            int quantita = showPopUpPietreInsertValue(setIconPopUp("stone.png"));
            if (!inventario.detractPietre(quantita)) {
                message = "NON hai abbastanza pietre";
                showPopUpErrorMessage(message, title, setIconPopUp("noPietre.png"));
            } else {
                inventario.addStackMoneta(quantita / Pietra.VALORE);
            }
        } else if (conversione == 1) {//Diamanti selezionati
            int quantita = showPopUpDiamantiInsertValue(setIconPopUp("diamante.png"));
            if (!inventario.detractDiamanti(quantita)) {
                message = "NON hai abbastanza diamanti";
                showPopUpErrorMessage(message, title, setIconPopUp("noDiamanti.png"));
            } else {
                inventario.addStackMoneta(quantita * Diamante.VALORE);
            }
        }
    }//end method interazioneShop()

    public void interazioneUpgradeStation() {
        Object[] categorieUpgrade = {"Carburante", "Potenza", "Texture"};
        message = "Quale upgrade vuoi fare?";
        title = "Upgrade Station";
        int selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("levelUp.png"), categorieUpgrade, categorieUpgrade[0]);

        Upgrade upgrade = new Upgrade(giocatore, inventario);
        switch (selectedUpgrade) {
            case 0: //Upgrade "Carburante"
                //Ottengo il valore del prossimo upgrade del carburante
                int upgradeCarburante = upgrade.getUpgradeCarburante();
                if (upgradeCarburante != -1) { //Controllo se NON sono al livello massimo
                    message = "Upgrade, costo: " + COSTOUPGRADE[upgrade.getIDCarburante()] + " \n Carburante: " + giocatore.getCarburanteMax() + " -> " + upgrade.getUpgradeCarburante();
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("upgradeFuelTank.png"), SCELTE, SCELTE[0]);
                    //Seleziona di potenziare il carburante
                    if (selectedUpgrade == 0) {
                        //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                        if (!upgrade.upgradeCarburante()) {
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
                int upgradePotenza = upgrade.getUpgradePotenza();
                if (upgradePotenza != -1) {
                    message = "Upgrade, costo: " + COSTOUPGRADE[upgrade.getIDPotenza()] + " \n Potenza: " + giocatore.getPotenza() + " -> " + upgrade.getUpgradePotenza();
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("upgradePickaxe.png"), SCELTE, SCELTE[0]);
                    if (selectedUpgrade == 0) {
                        if (!upgrade.upgradePotenza()) {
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
                int selectedTexture = showPopUpTexture(setIconPopUp("texture.png")) - 1;
                //Controllo se è disponibile la texture selezionata
                if (upgrade.checkTexture(selectedTexture)) {
                    gameplay.refreshTexturePack(selectedTexture + 1);
                    gameplay.refreshGUI(matrice, giocatore);
                } else { //La texture non è disponibile
                    message = "Texture NON disponibile \n Il costo è pari a: 20 Monete \n Vuoi comprarla?";
                    selectedUpgrade = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("texture.png"), SCELTE, SCELTE[0]);
                    //Controllo se vuole comprare la texture
                    if (selectedUpgrade == 0) {
                        if (upgrade.shopTexture()) {
                            giocatore.setTextureSbloccate(selectedTexture);
                            gameplay.refreshTexturePack(selectedTexture + 1);
                            gameplay.refreshGUI(matrice, giocatore);
                        } else {
                            message = "NON hai abbastanza monete";
                            showPopUpErrorMessage(message, title, setIconPopUp("noMonete.png"));
                        }
                    }
                }
                break;//End case 2 (Acquisto texture)
        }
    }//End method interazioneUpgradeStation()

    public void interazioneESC() {
        message = "Vuoi salvare il gioco?";
        title = "MinerMania";
        int saveGame = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("savedGame.png"), SCELTE, SCELTE[0]);
        //Controllo se l'utente ha scelto di salvare il gioco
        if (saveGame == 0) {//L'utente ha selezionato di voler salvare il gioco
            try {
                new WriteJSON().writeFile(matrice, inventario, giocatore);
            } catch (IOException ex) {
                message = "Errore nel salvataggio del gioco";
                showPopUpErrorMessage(message, title, setIconPopUp("noSavedGame.png"));
            }
        }
        message = "Vuoi chiudere il gioco?";
        int closeGame = showPopUp(message, title, JOptionPane.YES_NO_OPTION, setIconPopUp("closeGame.png"), SCELTE, SCELTE[0]);
        //Controllo se l'utente ha scelto di chiudere il gioco
        if (closeGame == 0) {//L'utente ha selezionato di voler chiudere il gioco
            //Chiudio il gioco
            System.exit(0);
        }
    }//end method interazioneESC()

}//end class
