package minermania;

import minermania.player.Player;
import java.io.IOException;
import minermania.matrix.Matrix;
import minermania.player.Inventory;
import minermania.json.ReadJSON;
import minermania.graphics.MainGUI;
import minermania.graphics.DrawingPanel;
import static minermania.graphics.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.graphics.DrawingPanel.TEXTUREHEIGHTWIDHT;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrix matrice = new Matrix();
        matrice.createMatrix();

        ReadJSON readJSON = new ReadJSON();
        //leggo i valori di default
        readJSON.readDefaultValue();
        Player giocatore = readJSON.getGiocatore();
        Inventory inventario = readJSON.getInventario();

        MainGUI gui = new MainGUI(matrice, giocatore, inventario);

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrice.setXY((int) (matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        gui.updateGUI(matrice, giocatore);

        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        giocatore.setXY(matrice.COLUMNS / 2, -1);
    }
}//End class
