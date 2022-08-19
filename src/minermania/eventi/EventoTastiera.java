package minermania.eventi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.grafica.DrawingPanel;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import minermania.grafica.MainGUI;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;
import javax.swing.Timer;
import minermania.Gameplay;
import static minermania.grafica.DrawingPanel.UNITDIMENSIONXGAS;
import static minermania.grafica.DrawingPanel.UNITDIMENSIONXSHOP;
import minermania.oggettiPosizionabili.elementi.*;
import minermania.suoni.ThreadAudio;

public class EventoTastiera implements KeyListener, ActionListener {

    public static final int MILLIS_HIT_AUDIO = 1000;
    public static final int COSTORIFORNIMENTO = 5;
    public static final int MILLIS_HIT_DELAY = 150;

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
    private int interationTimerHit = 2;
    private boolean ableToHit = true;

    PopUp popUp = new PopUp();

    private static boolean isPressed = false;

    private Timer timerCarburante = new Timer(5, this);
    private Timer timerHitElemento = new Timer(MILLIS_HIT_DELAY, this);

    private Gameplay gameplay;
    

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == this.timerCarburante) {
            //Timer carburante
            if (giocatore.detractCarburante(1)) {
                gameplay.refreshCarburante(giocatore.getCarburante(), giocatore.getCarburanteMax());
            } else {
                //Disattivare il timer -> dare la possibilità di tornare in vita con gemme
                stopTimer(timerCarburante);
                popUp.showPopUpErrorMessage("Carburante finito \n Verrà sottratto un diamante per continuare a giocare", "No Fuel", popUp.setIconPopUp("noFuelTank.png"));
                if (inventario.detractDiamanti(1)) {
                    giocatore.setCarburante(giocatore.getCarburanteMax());
                    startTimer(timerCarburante);
                } else {
                    //Ripristino il gioco
                    gameplay.resetGame();
                    setAttributi();
                }
            }
        }
        
        //Utilità: sincronizza le hit ai blocchi con il clock del timer
        //Dopo due cicli di clock il timer viene spento.
        if (e.getSource() == this.timerHitElemento) {
            if (interationTimerHit-- == 0) {
                interationTimerHit = 2;
                ableToHit = true;
                stopTimer(timerHitElemento);
            }
        }

        giocatore.detractCarburante(1);
        gameplay.refreshCarburante(giocatore.getCarburante(), giocatore.getCarburanteMax());
    }//end actionPerformed()

    public EventoTastiera(Gameplay gameplay) {
        this.gameplay = gameplay;
        setAttributi();
    }//End constructor

    private void setAttributi() {
        matrice = gameplay.getMatrice();
        inventario = gameplay.getInventario();
        giocatore = gameplay.getGiocatore();
        popUp.setAttributi(gameplay);
        startTimer(timerCarburante);
    }//End method setAttributi()

    @Override
    public void keyPressed(KeyEvent e) {

        if (!gameplay.isRendering()) {
            //Se eseguo tasti diversi da E ed ESC allora ho un interazione con la matrice
            if ((e.getKeyCode() != KeyEvent.VK_E) && (e.getKeyCode() != KeyEvent.VK_ESCAPE)) {
                actionMatrixPlayer(e);
            } else {
                //Debugging
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_E:
                        stopTimer(timerCarburante);//Il gioco si blocca fino al termine del metodo actionGasStationShop()
                        actionGasStationShopUpgradeStation();
                        startTimer(timerCarburante);
                        break;
                    case KeyEvent.VK_ESCAPE:
                        stopTimer(timerCarburante);//Il gioco si blocca fino al termine del metodo actionSaveGameExit()
                        actionSaveGameExit();
                        startTimer(timerCarburante);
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
        if ((elemento.getID() > Vuoto.ID && elemento.getDurezza() > 0)) {
            //Produco il suono dell'elelemento toccato
            new ThreadAudio(elemento.getAudioPathName(), MILLIS_HIT_AUDIO).start();
        }
    }

    private void actionMatrixPlayer(KeyEvent e) {

        elementoRiga = giocatore.getY(); //Numero della riga dell'elemento sulla matrice
        elementoColonna = giocatore.getX(); //Numero della colonna dell'elemento sulla matrice
        matriceX = matrice.getX();
        matriceY = matrice.getY();
        
        controlloKeyTastiera(e);

        //Ricavo l'elemento che sto colpendo
        elemento = matrice.getOggettoPosizionabile(elementoRiga, elementoColonna);

        //Controllo se è una bomba e se è spenta (!accesa = true)
        if (elemento.getID() == Bomba.ID && !((Bomba) elemento).getStatusBomba()) {
            audioStart();
            //Imposto la durezza della bomba uguale a 0, così "non" la posso più colpire    
            elemento.setDurezza(0);
            //Imposto la bomba come accesa
            ((Bomba) elemento).setStatusBomba(true);
            //Avvio il Thread per gestire l'esplosione
            new ThreadEsplosione((Bomba) elemento, gameplay).start();

        } else if (ableToHit) {
            ableToHit = false;
            audioStart();
            startTimer(timerHitElemento);
            if (matrice.hitElemento(elemento, giocatore.getPotenza(), inventario)) {
                //Sposto il giocatore in modo tale che rimane sempre al centro
                giocatore.setXY(elementoColonna, elementoRiga);
                matrice.setTargetXY(matriceX, matriceY);
                stopTimer(timerHitElemento);
                ableToHit = true;
            }
        }
        
        gameplay.refreshDurezza(elemento.getDurezza(), elemento.getDurezzaMax());
        gameplay.refreshInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
        gameplay.refreshGUI(matrice, giocatore);
        isPressed = false;
    }//end method actionMatrixPlayer()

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
    }//end method controlloKeyTastiera()

    private void actionGasStationShopUpgradeStation() {
        int originalXStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5) - 1; //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXShop = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5) - 1; //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
        int originalXUpgradeStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5) - 1; //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

        int giocatoreX = giocatore.getX();
        int giocatoreY = giocatore.getY();

        //Controllo interazione con Gas Station
        if (giocatoreY == -1 && ((giocatoreX >= originalXStation) && (giocatoreX <= originalXStation + UNITDIMENSIONXGAS + 1))) {//+1 voglio un blocco più avanti
            popUp.interazioneGasStation();
        }
        //Controllo interazione con lo Shop
        if (giocatoreY == -1 && ((giocatoreX >= originalXShop) && (giocatoreX <= originalXShop + UNITDIMENSIONXSHOP + 1))) {
            popUp.interazioneShop();
        }

        //Controllo interazione con Upgrade Station
        if (giocatoreY == -1 && (((giocatoreX >= originalXUpgradeStation) && (giocatoreX <= originalXUpgradeStation + UNITDIMENSIONXSHOP + 1)))) {
            //popUp.interazioneUpgradeStation(giocatore, inventario, matrice, gui);
            popUp.interazioneUpgradeStation();
        }

        gameplay.refreshDurezza(elemento.getDurezza(), elemento.getDurezzaMax());
        gameplay.refreshInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
    }//end method actionGasStationShopUpgradeStation()

    public void actionSaveGameExit() {
        popUp.interazioneESC();
    }//end method actionSaveGameExit()

    @Override
    public void keyTyped(KeyEvent e) {
    }//End method keyTyped()

    @Override
    public void keyReleased(KeyEvent e) {
    }//End method keyPressed()

}//end class
