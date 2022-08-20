package minermania.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import minermania.Gameplay;
import minermania.matrix.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.graphics.MainGUI;
import minermania.placeables.elements.Bomb;
import minermania.sounds.ThreadAudio;
import java.sql.Timestamp;

public class ThreadExplosion extends Thread implements ActionListener {

    public static final int MILLISEXPLOSION = 2000;

    private Timer timerEsplosione = new Timer(MILLISEXPLOSION, this);

    private Bomb bomba;
    private Matrix matrice;
    private Inventory inventario;
    private Player giocatore;
    private Gameplay gameplay;

    public ThreadExplosion(Bomb bomba, Gameplay gameplay) {
        this.bomba = bomba;
        this.gameplay = gameplay;
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Esplosione " + timestamp);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        boolean isDead = matrice.esplosione(bomba, giocatore, inventario);
        //Riproduce SOLO il suono dell'esplosione (NON l'accensione)
        new ThreadAudio(Bomb.AUDIOESPLOSIONEPATHNAME, MILLISEXPLOSION).start();
        gameplay.refreshInventario(inventario.getPietre(), inventario.getMonete(), inventario.getDiamanti());

        //Verifico se qualche Thread sta renderizzando
        if (!MainGUI.isRendering()) {
            //Nessuno sta renderizzando
            gameplay.refreshGUI(matrice, giocatore);
        }

        timerEsplosione.stop();
        //Imposto lo spegnimento della bomba
        bomba.setStatusBomba(false);

        //Controllo se è morto il player
        if (isDead) {
            new PopUp().showPopUpMorte("Sei stato colpito dal raggio della bomba \n "
                    + "Verrà sottrato 1 diamante per tornare in vita", "DEAD", "seiMorto.png");
            //Controllo se non ha diamanti
            if (!inventario.detractDiamanti(1)) {
                //Ripristino il gioco
                gameplay.resetGame();
            }
        }

    }

}
