package minermania.events;

import minermania.placeables.elements.Empty;
import minermania.placeables.elements.Bomb;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import minermania.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.graphics.DrawingPanel;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import minermania.graphics.MainGUI;
import minermania.placeables.Placeable;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;
import javax.swing.Timer;
import minermania.Gameplay;
import static minermania.graphics.DrawingPanel.UNITDIMENSIONXGAS;
import static minermania.graphics.DrawingPanel.UNITDIMENSIONXSHOP;
import minermania.graphics.Homepage;
import minermania.sounds.ThreadAudio;

public class KeyboardEvents implements KeyListener, ActionListener {

    public static final int MILLIS_HIT_AUDIO = 1000;
    public static final int FUELCOST = 5;
    public static final int MILLIS_HIT_DELAY = 150;

    private Matrix matrix;
    private MainGUI gui;
    private Player player;
    private Inventory inventory;
    public static final int STEP = 1;
    private int elementRow;
    private int elementColumn;
    private int Xmatrix;
    private int Ymatrix;
    private Placeable element;
    private Bomb bomb;
    private int interationTimerHit = 2;
    private boolean ableToHit = true;

    PopUp popUp = new PopUp();

    private static boolean isPressed = false;

    private Timer fuelTimer = new Timer(5, this);
    private Timer elementHitTimer = new Timer(MILLIS_HIT_DELAY, this);

    private Gameplay gameplay;

    @Override
    public void actionPerformed(ActionEvent e) {

        if (Homepage.inOptions) {
            return;
        }

        if (e.getSource() == this.fuelTimer) {
            //Timer carburante
            if (player.detractFuel(1)) {
                gameplay.refreshFuel(player.getFuel(), player.getFuelMax());
            } else {
                //Disattivare il timer -> dare la possibilità di tornare in vita con gemme
                stopTimer(fuelTimer);
                popUp.showPopUpErrorMessage("Carburante finito \n Verrà sottratto un diamante per continuare a giocare", "No Fuel", popUp.setIconPopUp("noFuelTank.png"));
                if (inventory.detractDiamonds(1)) {
                    player.setFuel(player.getFuelMax());
                    startTimer(fuelTimer);
                } else {
                    //Ripristino il gioco
                    gameplay.resetGame();
                    setGameplay(gameplay);
                }
            }
        }

        //Utilità: sincronizza le hit ai blocchi con il clock del timer
        //Dopo due cicli di clock il timer viene spento.
        if (e.getSource() == this.elementHitTimer) {
            if (interationTimerHit-- == 0) {
                interationTimerHit = 2;
                ableToHit = true;
                stopTimer(elementHitTimer);
            }
        }

        player.detractFuel(1);
        gameplay.refreshFuel(player.getFuel(), player.getFuelMax());
    }//end actionPerformed()

    public KeyboardEvents(Gameplay gameplay) {
        setGameplay(gameplay);
    }//End constructor

    public void setGameplay(Gameplay gameplay) {
        this.gameplay = gameplay;
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
        popUp.setGameplay(gameplay);
        gameplay.refreshGUI(matrix, player);
        startTimer(fuelTimer);
    }//End method setAttributi()

    @Override
    public void keyPressed(KeyEvent e) {

        if (!gameplay.isRendering() && !Homepage.inOptions) {
            //Se eseguo tasti diversi da E ed ESC allora ho un interazione con la matrice
            if ((e.getKeyCode() != KeyEvent.VK_E) && (e.getKeyCode() != KeyEvent.VK_ESCAPE)) {
                actionMatrixPlayer(e);
            } else {
                //Debugging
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
    }

    private void actionMatrixPlayer(KeyEvent e) {

        elementRow = player.getY(); //Numero della riga dell'elemento sulla matrice
        elementColumn = player.getX(); //Numero della colonna dell'elemento sulla matrice
        Xmatrix = matrix.getX();
        Ymatrix = matrix.getY();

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

    private void keyCheck(KeyEvent e) {
        int playerStatus = 0;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_D:
                //Controllo necessario per gestire gli estremi
                //La matrice viene interrotta quando la prima/ultima riga/colonna raggiunge il centro dell'interfaccia
                if (Xmatrix < (Matrix.COLUMNS - 1) - (ELEMENTSONSCREEN / 2)) {
                    Xmatrix = Xmatrix + STEP;
                    elementColumn = elementColumn + STEP;
                    playerStatus = 1;
                }
                break;

            case KeyEvent.VK_A:
                if (Xmatrix > (-ELEMENTSONSCREEN / 2)) {
                    Xmatrix = Xmatrix - STEP;
                    elementColumn = elementColumn - STEP;
                    playerStatus = 2;
                }
                break;

            case KeyEvent.VK_W: //Da sistemare
                if (Ymatrix > -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    elementRow = elementRow - STEP;
                    Ymatrix = Ymatrix - STEP;
                    playerStatus = 3;
                }
                break;

            case KeyEvent.VK_S:
                if (Ymatrix < Matrix.ROWS - (DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2) {
                    Ymatrix = Ymatrix + STEP;
                    elementRow = elementRow + STEP;
                    playerStatus = 4;
                }
                break;
        }
        player.setPlayerDirection(playerStatus);
    }//end method controlloKeyTastiera()

    private void actionGasStationShopUpgradeStation() {
        int originalXStation = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5) - 1; //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXShop = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5) - 1; //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXUpgradeStation = ((Matrix.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5) - 1; //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

        int giocatoreX = player.getX();
        int giocatoreY = player.getY();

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

        gameplay.refreshHardness(element.getHardness(), element.getHardnessMax());
        gameplay.refreshInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());
    }//end method actionGasStationShopUpgradeStation()

    @Override
    public void keyTyped(KeyEvent e) {
    }//End method keyTyped()

    @Override
    public void keyReleased(KeyEvent e) {
    }//End method keyPressed()

}//end class
