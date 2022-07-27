package minermania.eventi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import minermania.Gameplay;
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
    private Inventario inventario;
    private Giocatore giocatore;
    private Gameplay gameplay;

    public ThreadEsplosione(Bomba bomba, Gameplay gameplay) {
        this.bomba = bomba;
        this.gameplay = gameplay;
        setAttributi();
    }//end constructor

    private void setAttributi() {
        matrice = gameplay.getMatrice();
        inventario = gameplay.getInventario();
        giocatore = gameplay.getGiocatore();
    }//end method setAttributi()

    @Override
    public void run() { //Metodo richiamato con il .start()
        timerEsplosione.start();
    }

    public void actionPerformed(ActionEvent e) {
        matrice.esplosione(bomba, inventario);
        //Riproduce SOLO il suono dell'esplosione (NON l'accensione)
        new ThreadAudio(Bomba.AUDIOESPLOSIONEPATHNAME, MILLISEXPLOSION).start();
        //new AudioPlayer(Bomba.AUDIOESPLOSIONEPATHNAME);
        gameplay.refreshInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());
        gameplay.refreshGUI(matrice, giocatore);
        timerEsplosione.stop();
        //Imposto lo spegnimento della bomba
        bomba.setStatusBomba(false);
    }

}
