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

public class ThreadExplosion extends Thread implements ActionListener {

    public static final int MILLISEXPLOSION = 2000;

    private Timer explosionTimer = new Timer(MILLISEXPLOSION, this);

    private Bomb bomb;
    private Matrix matrix;
    private Inventory inventory;
    private Player player;
    private Gameplay gameplay;

    public ThreadExplosion(Bomb bomba, Gameplay gameplay) {
        this.bomb = bomba;
        this.gameplay = gameplay;
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Explosion " + timestamp);
        setGameplay();
    }//end constructor

    private void setGameplay() {
        matrix = gameplay.getMatrix();
        inventory = gameplay.getInventory();
        player = gameplay.getPlayer();
    }//end method setAttributi()

    @Override
    public void run() { //Metodo richiamato con il .start()
        explosionTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        boolean isDead = matrix.explosion(bomb, player, inventory);
        //Riproduce SOLO il suono dell'esplosione (NON l'accensione)
        new ThreadAudio(Bomb.AUDIOEXPLOSIONPATHNAME, MILLISEXPLOSION).start();
        gameplay.refreshInventory(inventory.getStones(), inventory.getCoins(), inventory.getDiamonds());

        //Verifico se qualche Thread sta renderizzando
        if (!MainGUI.isRendering()) {
            //Nessuno sta renderizzando
            gameplay.refreshGUI(matrix, player);
        }

        explosionTimer.stop();
        //Imposto lo spegnimento della bomba
        bomb.setBombStatus(false);

        //Controllo se è morto il player
        if (isDead) {
            new PopUp().showPopUpDead("Sei stato colpito dal raggio della bomba \n "
                    + "Verrà sottrato 1 diamante per tornare in vita", "DEAD", "gameOver.png");
            //Controllo se non ha diamanti
            if (!inventory.detractDiamonds(1)) {
                //Ripristino il gioco
                gameplay.resetGame();
            }
            gameplay.refreshTopPanel();
        }

    }

}
