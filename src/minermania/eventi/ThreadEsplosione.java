package minermania.eventi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import minermania.grafica.MainGUI;
import minermania.oggettiPosizionabili.elementi.Bomba;
import minermania.suoni.AudioPlayer;
import minermania.suoni.ThreadAudio;

public class ThreadEsplosione extends Thread implements ActionListener {
    
    public static final int MILLISEXPLOSION = 2000;
    
    private Timer timerEsplosione = new Timer(MILLISEXPLOSION, this);
    
    private Bomba bomba;
    private Matrice matrice;
    private MainGUI gui;
    private Inventario inventario;
    private Giocatore giocatore;

    public ThreadEsplosione(Bomba bomba, Matrice matrice, MainGUI gui, Inventario inventario, Giocatore giocatore) {
        this.bomba = bomba;
        this.matrice = matrice;
        this.gui = gui;
        this.inventario = inventario;
        this.giocatore = giocatore;
    }
    
    @Override
    public void run() { //Metodo richiamato con il .start()
        timerEsplosione.start();
    }

    public void actionPerformed(ActionEvent e) {
        matrice.esplosione(bomba, inventario);
        //Riproduce SOLO il suono dell'esplosione (NON l'accensione)
        new ThreadAudio(Bomba.AUDIOESPLOSIONEPATHNAME, MILLISEXPLOSION).start();
        //new AudioPlayer(Bomba.AUDIOESPLOSIONEPATHNAME);
        gui.updateTopPanelInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
        gui.updateGUI(matrice, giocatore);
        timerEsplosione.stop();
        //Imposto lo spegnimento della bomba
        bomba.setStatusBomba(false);
    }

}
