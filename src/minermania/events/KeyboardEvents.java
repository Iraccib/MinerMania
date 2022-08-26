package minermania.events;

import minermania.placeables.elements.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import minermania.Matrix;
import minermania.player.*;
import minermania.graphics.DrawingPanel;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import minermania.placeables.Placeable;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import javax.swing.Timer;
import minermania.Gameplay;
import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;
import static minermania.Gameplay.MULTIPLIER_FUEL;
import static minermania.Gameplay.REDUCTION_TIMER;
import static minermania.graphics.DrawingPanel.UNITDIMENSIONXGAS;
import static minermania.graphics.DrawingPanel.UNITDIMENSIONXSHOP;
import minermania.graphics.Homepage;
import static minermania.graphics.Homepage.fastMode;
import minermania.sounds.ThreadAudio;

public class KeyboardEvents implements KeyListener, ActionListener {

    //Attributi:
    //Costanti
    public static final int MILLIS_HIT_AUDIO = 1000;
    public static final int MILLIS_HIT_DELAY = 150;
    public static final int STEP = 1;
    public static final int QUANTITY_DETRACT_FUEL = 1;

    //Timer
    private Timer fuelTimer = new Timer(5, this);
    private Timer elementHitTimer;

    private int elementRow;
    private int elementColumn;
    private int Xmatrix;
    private int Ymatrix;
    private int interationTimerHit = 2;
    private boolean ableToHit = true;

    private static boolean isPressed = false;

    private Matrix matrix;
    private Player player;
    private Inventory inventory;
    private Gameplay gameplay;
    private Placeable element;
    private Bomb bomb;
    private PopUp popUp = new PopUp();

    //Metodi:
    //Metodo richiamato dai timer
    @Override
    public void actionPerformed(ActionEvent e) {

        //Controllo se sono nelle impostazioni
        if (Homepage.inOptions) {
            //Se sono nella schermata delle impostazioni non faccio nulla
            System.out.println("Sono nella schermata impostazioni, devo stoppare il timer");
            return;
        }

        //Controllo da chi è stato richiamato il metodo
        if (e.getSource() == this.fuelTimer) {
            //Timer carburante, detrae ad ogni clock del timer un certo quantitativo
            if (player.detractFuel(QUANTITY_DETRACT_FUEL * MULTIPLIER_FUEL)) {
                gameplay.refreshFuel();
            } else {//Ho finito il carburante
                //Disattivare il timer -> dare la possibilità di tornare in vita con gemme
                stopTimer(fuelTimer);

                if (fastMode) {//FastMode: On
                    popUp.showPopUpErrorMessage("Carburante finito \n Verranno sottratti " + MULTIPLIER_ELEMENTS_UPGRADE
                            + " diamanti per tornare in vita", "No Fuel", popUp.setIconPopUp("noFuelTank.png"));
                } else {//FastMode: Off
                    popUp.showPopUpErrorMessage("Carburante finito \n Verrà sottratto 1 diamante per continuare a giocare",
                            "No Fuel", popUp.setIconPopUp("noFuelTank.png"));
                }
                //Detraggo i diamanti
                if (inventory.detractDiamonds(MULTIPLIER_ELEMENTS_UPGRADE)) {
                    //Se si ha il diamante il gioco riprende a funzionare
                    player.setFuel(player.getFuelMax());
                    startTimer(fuelTimer);
                } else {//Diamanti non sufficienti
                    //Ripristino il gioco
                    gameplay.resetGame();
                    setGameplay(gameplay);
                }
            }
        }

        //Utilità: sincronizza le hit ai blocchi con il clock del timer
        //Dopo due cicli di clock il timer viene spento ed è possibile colpire di nuovo i blocchi.
        if (e.getSource() == this.elementHitTimer) {
            if (interationTimerHit-- == 0) {
                interationTimerHit = 2;
                ableToHit = true;
                stopTimer(elementHitTimer);
            }
        }
    }//end actionPerformed()

    //Salvo i parametri e faccio partire il gioco
    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
        popUp.setGameplay(gameplay);
        gameplay.refreshGUI(matrix, player);
        elementHitTimer = new Timer(MILLIS_HIT_DELAY / REDUCTION_TIMER, this);
        startTimer(fuelTimer);
    }//end method setGameplay()

    //Cattura i tasti premuti
    @Override
    public void keyPressed(KeyEvent e) {
        //Controllo se l'interfaccia NON si stia renderizzando e se NON sono nell'homepage
        if (!gameplay.isRendering() && !Homepage.inOptions) {
            //Se eseguo tasti diversi da E ed ESC allora ho un interazione con la matrice
            if ((e.getKeyCode() != KeyEvent.VK_E) && (e.getKeyCode() != KeyEvent.VK_ESCAPE)) {
                actionMatrixPlayer(e);
            } else {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_E:
                        stopTimer(fuelTimer);//Il gioco si blocca fino al termine del metodo actionGasStationShop()
                        actionGasStationShopUpgradeStation();
                        startTimer(fuelTimer);
                        break;
                    case KeyEvent.VK_ESCAPE:
                        stopTimer(fuelTimer);//Il gioco si blocca fino al termine del metodo actionSaveGameExit()
                        gameplay.setVisibleOptions();
                        break;
                }
            }
        }
    }//end method keyReleased()

    //Meotodi per avviare e stoppare un timer
    public void startTimer(Timer timer) {
        timer.start();
    }

    public void stopTimer(Timer timer) {
        timer.stop();
    }

    //Si occupa di avviare l'audio del blocco (NON vuoto) toccato
    private void audioStart() {
        //Controllo se NON è un elemento vuoto e se ha durezza >0
        if ((element.getID() > Empty.ID && element.getHardness() > 0)) {
            //Produco il suono dell'elelemento toccato
            new ThreadAudio(element.getAudioPathName(), MILLIS_HIT_AUDIO).start();
        }
    }//end method audioStart()

    //Interagisce con la matrice a livello logico
    private void actionMatrixPlayer(KeyEvent e) {

        elementRow = player.getY(); //Numero della riga dell'elemento sulla matrice
        elementColumn = player.getX(); //Numero della colonna dell'elemento sulla matrice
        //Coordinate matrice
        Xmatrix = matrix.getX();
        Ymatrix = matrix.getY();

        //Salva l'interazione richiesta dall'utente
        keyCheck(e);

        //Ricavo l'elemento che sto colpendo
        element = matrix.getPlaceable(elementRow, elementColumn);

        //Controllo se è una bomba e se è spenta (!accesa = true)
        if (element.getID() == Bomb.ID && !((Bomb) element).getBombStatus()) {
            audioStart();
            //Imposto la durezza della bomba uguale a 0, così "non" la posso più colpire    
            element.setHardness(0);
            //Imposto la bomba come accesa
            ((Bomb) element).setBombStatus(true);
            //Avvio il Thread per gestire l'esplosione
            new ThreadExplosion((Bomb) element, gameplay).start();
        } else if (ableToHit) {
            ableToHit = false;
            audioStart();
            startTimer(elementHitTimer);
            if (matrix.hitElement(element, player.getPower(), inventory)) {
                //Sposto il giocatore in modo tale che rimane sempre al centro
                player.setXY(elementColumn, elementRow);
                matrix.setTargetXY(Xmatrix, Ymatrix);
                stopTimer(elementHitTimer);
                ableToHit = true;
            }
        }

        gameplay.refreshHardness(element.getHardness(), element.getHardnessMax());
        gameplay.refreshInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
        gameplay.refreshGUI(matrix, player);
        isPressed = false;
    }//end method actionMatrixPlayer()

    //Controlla l'interazione richiesta dall'utente
    //Salva sia il target della matrice sia dell'elemento da colpire, e pure la direzione del giocatore
    private void keyCheck(KeyEvent e) {
        int playerStatus = 0;
        //Controllo il tasto premuto
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                //Controllo necessario per gestire gli estremi
                //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                if (Xmatrix < (Matrix.COLUMNS - 1) - (ELEMENTSONSCREEN / 2)) {
                    Xmatrix = Xmatrix + STEP;
                    elementColumn = elementColumn + STEP;
                    playerStatus = 1; //1 -> destra
                }
                break;

            case KeyEvent.VK_A:
                if (Xmatrix > (-ELEMENTSONSCREEN / 2)) {
                    Xmatrix = Xmatrix - STEP;
                    elementColumn = elementColumn - STEP;
                    playerStatus = 2;//2 -> sinistra
                }
                break;

            case KeyEvent.VK_W: //Da sistemare
                if (Ymatrix > -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    elementRow = elementRow - STEP;
                    Ymatrix = Ymatrix - STEP;
                    playerStatus = 3;//3 -> sopra
                }
                break;

            case KeyEvent.VK_S:
                if (Ymatrix < Matrix.ROWS - (DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    Ymatrix = Ymatrix + STEP;
                    elementRow = elementRow + STEP;
                    playerStatus = 4;//4 -> sotto
                }
                break;
        }
        player.setPlayerDirection(playerStatus);
    }//end method keyCheck()

    //Gestisce l'interazione con le strutture
    private void actionGasStationShopUpgradeStation() {
        int originalXStation = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5) - 1; //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXShop = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5) - 1; //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXUpgradeStation = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5) - 1; //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

        int giocatoreX = player.getX();
        int giocatoreY = player.getY();

        //Legenda interazione con strutture
        //Asse Y: l'interazione è possibile solo se il giocatore e la struttura sono sulla stessa coordinata
        //Asse X: l'interazione è possibile non solo quando si è sovrapposti con la struttura ma anche un blocco in più dei suoi estremi
        //Controllo interazione con Gas Station
        if (giocatoreY == -1 && ((giocatoreX >= originalXStation) && (giocatoreX <= originalXStation + UNITDIMENSIONXGAS + 1))) {//+1 voglio un blocco più avanti
            popUp.gasStationAction();
        }
        //Controllo interazione con lo Shop
        if (giocatoreY == -1 && ((giocatoreX >= originalXShop) && (giocatoreX <= originalXShop + UNITDIMENSIONXSHOP + 1))) {
            popUp.shopAction();
        }

        //Controllo interazione con Upgrade Station
        if (giocatoreY == -1 && (((giocatoreX >= originalXUpgradeStation) && (giocatoreX <= originalXUpgradeStation + UNITDIMENSIONXSHOP + 1)))) {
            //popUp.interazioneUpgradeStation(giocatore, inventario, matrice, gui);
            popUp.upgradeStationAction();
        }
        //Aggiorno i dati
        gameplay.refreshHardness(element.getHardness(), element.getHardnessMax());
        gameplay.refreshInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
    }//end method actionGasStationShopUpgradeStation()

    //--------------------------------------------------------------------------
    //Metodi non utilizzati, importati da KeyListener
    @Override
    public void keyTyped(KeyEvent e) {
    }//end method keyTyped()

    @Override
    public void keyReleased(KeyEvent e) {
    }//end method keyPressed()
    //--------------------------------------------------------------------------

}//end class
