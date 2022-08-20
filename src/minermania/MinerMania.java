package minermania;

import minermania.player.Player;
import java.io.IOException;
import minermania.Matrix;
import minermania.player.Inventory;
import minermania.json.ReadJSON;
import minermania.graphics.MainGUI;
import minermania.graphics.DrawingPanel;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrix matrix = new Matrix();
        matrix.createMatrix();

        ReadJSON readJSON = new ReadJSON();
        //leggo i valori di default
        readJSON.readDefaultValue();
        Player player = readJSON.getPlayer();
        Inventory inventory = readJSON.getInventory();

        MainGUI gui = new MainGUI(matrix, player, inventory);

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrix.setXY((int) (matrix.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        gui.updateGUI(matrix, player);

        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        player.setXY(matrix.COLUMNS / 2, -1);
    }
}//End class
