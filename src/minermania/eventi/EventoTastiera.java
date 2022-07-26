package minermania.eventi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import javax.swing.JOptionPane;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.grafica.DrawingPanel;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import minermania.grafica.MainGUI;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import javax.swing.Timer;
import minermania.giocatore.Upgrade;
import static minermania.giocatore.Upgrade.COSTOUPGRADE;
import static minermania.grafica.DrawingPanel.UNITDIMENSIONXGAS;
import static minermania.grafica.DrawingPanel.UNITDIMENSIONXSHOP;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.elementi.*;
import minermania.suoni.ThreadAudio;

public class EventoTastiera implements KeyListener, ActionListener {

    public static final int MILLISHIT = 1000;
    public static final int COSTORIFORNIMENTO = 5;
    public static final Object[] SCELTE = {"Si", "No"};

    private Matrice matrice;
    private MainGUI gui;
    private Giocatore giocatore;
    private Inventario inventario;
    public static final int STEP = 1;
    private int elementoRiga;
    private int elementoColonna;
    private int matriceX;
    private int matriceY;
    private OggettoPosizionabile elemento;
    private Bomba bomba;

    PopUp popUp = new PopUp();

    private Timer timerCarburante = new Timer(5, this);
    private Timer timerAnimazioni = new Timer(5, this);

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == this.timerCarburante) {
            //Timer carburante
            if (giocatore.detractCarburante(1)) {
                gui.updateTopPanelCarburante(giocatore.getCarburante(), giocatore.getCarburanteMax());
            } else {
                //Disattivare il timer -> dare la possibilità di tornare in vita con gemme
                stopTimer(timerCarburante);
                popUp.showPopUpErrorMessage("Carburante finito \n Verrà sottratto un diamante per continuare a giocare", "No Fuel", popUp.setIconPopUp("noFuelTank.png"));
                if(inventario.detractDiamanti(1)){
                    giocatore.setCarburante(giocatore.getCarburanteMax());
                    startTimer(timerCarburante);                    
                }else{
                    //Ripristino il gioco
                    gui.resetGame(giocatore, inventario, matrice, this);
                }
            }
        } else if (e.getSource() == this.timerAnimazioni) {

        }

        giocatore.detractCarburante(1);
        gui.updateTopPanelCarburante(giocatore.getCarburante(), giocatore.getCarburanteMax());
    }

    public EventoTastiera(Matrice matrice, MainGUI gui, Giocatore giocatore, Inventario inventario) {
        this.matrice = matrice;
        this.gui = gui;
        this.giocatore = giocatore;
        this.inventario = inventario;
        startTimer(timerCarburante);
    }//End constructor

    @Override
    public void keyPressed(KeyEvent e) {

    }//End method keyPressed()

    @Override
    public void keyReleased(KeyEvent e) {

        //Se eseguo tasti diversi da E ed ESC allora ho un interazione con la matrice
        if ((e.getKeyCode() != KeyEvent.VK_E) && (e.getKeyCode() != KeyEvent.VK_ESCAPE)) {
            actionMatrixPlayer(e);
        } else {
            //Debugging
            switch (e.getKeyCode()) {
                case KeyEvent.VK_E:
                    stopTimer(timerCarburante);//Il gioco si blocca fino al termine del metodo actionGasStationShop()
                    actionGasStationShop();
                    actionUpgradeStation();
                    startTimer(timerCarburante);
                    break;
                case KeyEvent.VK_ESCAPE:
                    stopTimer(timerCarburante);//Il gioco si blocca fino al termine del metodo actionSaveGameExit()
                    actionSaveGameExit();
                    startTimer(timerCarburante);
                    break;
            }
        }
    }//End method keyReleased()

    @Override
    public void keyTyped(KeyEvent e) {

    }//End method keyTyped()

    public void startTimer(Timer timer) {
        timer.start();
    }

    public void stopTimer(Timer timer) {
        timer.stop();
    }

    private void actionMatrixPlayer(KeyEvent e) {

        elementoRiga = giocatore.getY(); //Numero della riga dell'elemento sulla matrice
        elementoColonna = giocatore.getX(); //Numero della colonna dell'elemento sulla matrice
        matriceX = matrice.getX();
        matriceY = matrice.getY();

        controlloKeyTastiera(e);

        //Ricavo l'elemento che sto colpendo
        elemento = matrice.getOggettoPosizionabile(elementoRiga, elementoColonna);

        //Controllo se NON è un elemento vuoto e se ha durezza >0
        if (elemento.getID() > Vuoto.ID && elemento.getDurezza() > 0) {
            //Produco il suono dell'elelemento toccato
            new ThreadAudio(elemento.getAudioPathName(), MILLISHIT).start();
        }

        //Controllo se è una bomba e se è spenta (!accesa = true)
        if (elemento.getID() == Bomba.ID && !((Bomba) elemento).getStatusBomba()) {
            //Imposto la durezza della bomba uguale a 0, così "non" la posso più colpire    
            elemento.setDurezza(0);
            //Imposto la bomba come accesa
            ((Bomba) elemento).setStatusBomba(true);
            //Avvio il Thread per gestire l'esplosione
            new ThreadEsplosione((Bomba) elemento, matrice, gui, inventario, giocatore).start();

        } else if (matrice.hitElemento(elemento, giocatore, inventario)) {
            //Sposto la matrice
            matrice.setXY(matriceX, matriceY);
            //Sposto il giocatore in modo tale che rimane sempre al centro
            giocatore.setXY(elementoColonna, elementoRiga);
        }
        gui.updateTopPanelDurezza(elemento.getDurezza(), elemento.getDurezzaMax());
        gui.updateTopPanelInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
        gui.updateGUI(matrice, giocatore);

    }//End method actionMatrixPlayer()

    private void controlloKeyTastiera(KeyEvent e) {
        int statusGiocatore = 0;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                //Controllo necessario per gestire gli estremi
                //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                if (matriceX < (Matrice.COLUMNS - 1) - (ELEMENTSONSCREEN / 2)) {
                    matriceX = matriceX + STEP;
                    elementoColonna = elementoColonna + STEP;
                    statusGiocatore = 1;
                }
                break;

            case KeyEvent.VK_A:
                if (matriceX > (-ELEMENTSONSCREEN / 2)) {
                    matriceX = matriceX - STEP;
                    elementoColonna = elementoColonna - STEP;
                    statusGiocatore = 2;
                }
                break;

            case KeyEvent.VK_W: //Da sistemare
                if (matriceY > -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    elementoRiga = elementoRiga - STEP;
                    matriceY = matriceY - STEP;
                    statusGiocatore = 3;
                }
                break;

            case KeyEvent.VK_S:
                if (matriceY < Matrice.ROWS - (DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    matriceY = matriceY + STEP;
                    elementoRiga = elementoRiga + STEP;
                    statusGiocatore = 4;
                }
                break;
        }
        giocatore.setDirectionGiocatore(statusGiocatore);
    }//End method controlloKeyTastiera()

    private void actionGasStationShop() {
        int originalXStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5) - 1; //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXShop = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5) - 1; //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXUpgradeStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5) - 1; //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

        int giocatoreX = giocatore.getX();
        int giocatoreY = giocatore.getY();

        //Controllo interazione con Gas Station
        if (giocatoreY == -1 && ((giocatoreX >= originalXStation) && (giocatoreX <= originalXStation + UNITDIMENSIONXGAS + 1))) {//+1 voglio un blocco più avanti
            //Sto interagendo con la Gas Station
            int rifornimento = popUp.showPopUp("Vuoi fare rifornimento? \n Costo: 5 monete", "Gas Station", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("fuelTank.png"), SCELTE, SCELTE[0]);
            if (rifornimento == 0) {
                if (!inventario.detractMonete(COSTORIFORNIMENTO)) {
                    popUp.showPopUpErrorMessage("Monete NON sufficienti", "Gas Station", popUp.setIconPopUp("noMonete.png"));
                } else {
                    giocatore.setCarburante(giocatore.getCarburanteMax());
                }
            }
        }
        //Controllo interazione con lo Shop
        if (giocatoreY == -1 && ((giocatoreX >= originalXShop) && (giocatoreX <= originalXShop + UNITDIMENSIONXSHOP + 1))) {
            //Sto interagendo con lo Shop
            Object[] elementiDaConvertire = {"Pietre", "Diamanti", "Esci"};
            int conversione = popUp.showPopUp("Decidi cosa convertire in oro", "Shop", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("wallet.png"), elementiDaConvertire, elementiDaConvertire[0]);
            if (conversione == 0) {//Pietre selezionate
                int quantita = popUp.showPopUpPietreInsertValue(popUp.setIconPopUp("stone.png"));
                if (!inventario.detractPietre(quantita)) {
                    popUp.showPopUpErrorMessage("NON hai abbastanza pietre", "Shop", popUp.setIconPopUp("noPietre.png"));
                } else {
                    inventario.addStackMoneta(quantita * Pietra.VALORE);
                }
            } else if (conversione == 1) {//Diamanti selezionati
                int quantita = popUp.showPopUpPietreInsertValue(popUp.setIconPopUp("diamante.png"));
                if (!inventario.detractDiamanti(quantita)) {
                    popUp.showPopUpErrorMessage("NON hai abbastanza diamanti", "Shop", popUp.setIconPopUp("noDiamanti.png"));
                } else {
                    inventario.addStackMoneta(quantita * Diamante.VALORE);
                }
            }
        }

        gui.updateTopPanelDurezza(elemento.getDurezza(), elemento.getDurezzaMax());
        gui.updateTopPanelInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
    }//end method actionGasStationShop()

    //Metodo per gestire le azioni da fare dopo il tasto ESC
    public void actionSaveGameExit() {
        int saveGame = popUp.showPopUp("Vuoi salvare il gioco?", "MinerMania", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("savedGame.png"), SCELTE, SCELTE[0]);
        //Controllo se l'utente ha scelto di salvare il gioco
        if (saveGame == 0) {//L'utente ha selezionato di voler salvare il gioco
            try {
                new WriteJSON().writeFile(matrice, inventario, giocatore);
            } catch (IOException ex) {
                popUp.showPopUpErrorMessage("Errore nel salvataggio del gioco", "MinerMania", popUp.setIconPopUp("noSavedGame.png"));
            }
        }

        int closeGame = popUp.showPopUp("Vuoi chiudere il gioco?", "MinerMania", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("closeGame.png"), SCELTE, SCELTE[0]);
        //Controllo se l'utente ha scelto di chiudere il gioco
        if (closeGame == 0) {//L'utente ha selezionato di voler chiudere il gioco
            //Chiudio il gioco
            System.exit(0);
        }
    }//End method actionSaveGameExit()

    private void actionUpgradeStation() {
        int originalXUpgradeStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5) - 1; //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

        int giocatoreX = giocatore.getX();
        int giocatoreY = giocatore.getY();

        //Controllo interazione con Upgrade Station
        if (giocatoreY == -1 && (((giocatoreX >= originalXUpgradeStation) && (giocatoreX <= originalXUpgradeStation + UNITDIMENSIONXSHOP + 1)))) {

            Object[] categorieUpgrade = {"Carburante", "Potenza", "Texture"};
            int selectedUpgrade = popUp.showPopUp("Quale upgrade vuoi fare?", "Upgrade Station", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("levelUp.png"), categorieUpgrade, categorieUpgrade[0]);
            Upgrade upgrade = new Upgrade(giocatore, inventario);

            switch (selectedUpgrade) {
                case 0: //Upgrade "Carburante"
                    //Ottengo il valore del prossimo upgrade del carburante
                    int upgradeCarburante = upgrade.getUpgradeCarburante();
                    if (upgradeCarburante != -1) { //Controllo se NON sono al livello massimo
                        selectedUpgrade = popUp.showPopUp("Upgrade, costo: " + COSTOUPGRADE[upgrade.getIDCarburante()] + " \n Carburante: " + giocatore.getCarburanteMax() + " -> " + upgrade.getUpgradeCarburante(), "Upgrade Station", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("upgradeFuelTank.png"), SCELTE, SCELTE[0]);
                        //Seleziona di potenziare il carburante
                        if (selectedUpgrade == 0) {
                            //Controllo se ha abbastanza monete e faccio in caso l'upgrade
                            if (!upgrade.upgradeCarburante()) {
                                popUp.showPopUpErrorMessage("NON hai abbastanza monete", "Upgrade Station", popUp.setIconPopUp("noMonete.png"));
                            }
                        }
                    } else {
                        popUp.showPopUpErrorMessage("Hai già il MASSIMO livello del carbutante", "Upgrade Station", popUp.setIconPopUp("fuelTank.png"));
                    }
                    break;//End case 0 (Potenziamento carburante)

                case 1: //Upgrade "Potenza"
                    int upgradePotenza = upgrade.getUpgradePotenza();
                    if (upgradePotenza != -1) {
                        selectedUpgrade = popUp.showPopUp("Upgrade, costo: " + COSTOUPGRADE[upgrade.getIDPotenza()] + " \n Potenza: " + giocatore.getPotenza() + " -> " + upgrade.getUpgradePotenza(), "Upgrade Station", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("upgradePickaxe.png"), SCELTE, SCELTE[0]);
                        if (selectedUpgrade == 0) {
                            if (!upgrade.upgradePotenza()) {
                                popUp.showPopUpErrorMessage("NON hai abbastanza monete", "Upgrade Station", popUp.setIconPopUp("noMonete.png"));
                            }
                        }
                    } else {
                        popUp.showPopUpErrorMessage("Hai già il MASSIMO livello della potenza", "Upgrade Station", popUp.setIconPopUp("fuelTank.png"));
                    }
                    break; //End case 1 (Potenziamento potenza)

                case 2://Upgrade "Texture"
                    int selectedTexture = popUp.showPopUpTexture(popUp.setIconPopUp("texture.png")) - 1;
                    //Controllo se è disponibile la texture selezionata
                    if (upgrade.checkTexture(selectedTexture)) {
                        gui.setTexturePack(selectedTexture+1);
                        gui.updateGUI(matrice, giocatore);
                    } else { //La texture non è disponibile
                        selectedUpgrade = popUp.showPopUp("Texture NON disponibile \n Il costo è pari a: 20 Monete \n Vuoi comprarla?", "Upgrade Station", JOptionPane.YES_NO_OPTION, popUp.setIconPopUp("texture.png"), SCELTE, SCELTE[0]);
                        //Controllo se vuole comprare la texture
                        if (selectedUpgrade == 0) {
                            if (upgrade.shopTexture()) {
                                giocatore.setTextureSbloccate(selectedTexture);
                                gui.setTexturePack(selectedTexture+1);
                                gui.updateGUI(matrice, giocatore);
                            } else {
                                popUp.showPopUpErrorMessage("NON hai abbastanza monete", "Upgrade Station", popUp.setIconPopUp("noMonete.png"));
                            }
                        }
                    }
                    break;
            }
        }
    }//End method actionUpgradeStation()

    public void setAttributi(Matrice matrice, Inventario inventario, Giocatore giocatore) {
        this.matrice = matrice;
        this.inventario = inventario;
        this.giocatore = giocatore;
        startTimer(timerCarburante);
    }

}//End class
