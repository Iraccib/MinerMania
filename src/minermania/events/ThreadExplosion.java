package minermania.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import minermania.Gameplay;
import minermania.Matrix;
import minermania.player.Player;
import minermania.player.Inventory;
import minermania.graphics.MainGUI;
import minermania.placeables.elements.Bomb;
import minermania.sounds.ThreadAudio;
import java.sql.Timestamp;
import static minermania.Gameplay.MULTIPLIER_ELEMENTS_UPGRADE;
import static minermania.Gameplay.REDUCTION_TIMER;
import static minermania.graphics.Homepage.fastMode;

public class ThreadExplosion extends Thread implements ActionListener {

    //Attributi:
    //Costante in ms che quantifica al durata dell'esplosione
    public static final int MILLISEXPLOSION = 2 * 1000 / REDUCTION_TIMER;

    private Timer explosionTimer = new Timer(MILLISEXPLOSION, this);

    private Bomb bomb;
    private Matrix matrix;
    private Inventory inventory;
    private Player player;
    private Gameplay gameplay;

    //Metodi:
    public ThreadExplosion(Bomb bomba, Gameplay gameplay) {
        this.bomb = bomba;
        this.gameplay = gameplay;
        //Assegno un nome al Thread del tipo: "Thread Explosion 2022-12-31 11:01:13.984"
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Explosion " + timestamp);
        setGameplay();
    }//end constructor

    //Metodo per salvare gli attributi
    private void setGameplay() {
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
    }//end method setGameplay()

    @Override
    public void run() { //Metodo richiamato con il .start() del thread
        explosionTimer.start();
    }

    //Metodo richiamato dal timer
    @Override
    public void actionPerformed(ActionEvent e) {
        //Faccio esplodere la bomba a livello logico
        boolean isDead = matrix.explosion(bomb, player, inventory);
        //Riproduce SOLO il suono dell'esplosione (NON l'accensione)
        new ThreadAudio(Bomb.AUDIOEXPLOSIONPATHNAME, MILLISEXPLOSION).start();
        //Aggiorno l'inventario con i blocchi rotti dalla bomba
        gameplay.refreshInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());

        //Verifico se qualche Thread sta renderizzando
        if (!MainGUI.isRendering()) {
            //Nessuno sta renderizzando, allora avvio il rendering
            gameplay.refreshGUI(matrix, player);
        }

        //Fermo il timer
        explosionTimer.stop();
        //Imposto lo spegnimento della bomba
        bomb.setBombStatus(false);

        //Controllo se è morto il player
        if (isDead) {
            if (fastMode) {//FastMode: On
                new PopUp().showPopUpDead("Sei stato colpito dal raggio della bomba \n "
                        + "Verranno sottratti " + MULTIPLIER_ELEMENTS_UPGRADE + " diamanti per tornare in vita", "DEAD", "gameOver.png");
            } else {//FastMode: Off
                new PopUp().showPopUpDead("Sei stato colpito dal raggio della bomba \n "
                        + "Verrà sottrato 1 diamante per tornare in vita", "DEAD", "gameOver.png");
            }
            //Controllo se non ha diamanti
            if (!inventory.detractDiamonds(MULTIPLIER_ELEMENTS_UPGRADE)) {
                //Ripristino il gioco
                gameplay.resetGame();
            }
            //Aggiorno il topPanel con su scritto i diamanti rimanenti
            gameplay.refreshTopPanel();
        }

    }

}
