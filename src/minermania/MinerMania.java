package minermania;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Inventario;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import minermania.grafica.MainGUI;
import javax.swing.Timer;
import minermania.eventi.EventoTastiera;
import minermania.giocatore.*;
import minermania.grafica.DrawingPanel;
import static minermania.grafica.DrawingPanel.ELEMENTSONSCREEN;
import static minermania.grafica.DrawingPanel.TEXTUREHEIGHTWIDHT;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        matrice.createMatrix();

        OggettoPosizionabile[][] matriceGenerata = matrice.getMatriceOggettiPosizionabili();
        System.out.println("Matrice GENERATA:");
        for (int i = 0; i < Matrice.ROWS; i++) {
            for (int j = 0; j < Matrice.COLUMNS; j++) {
                System.out.print(matriceGenerata[i][j].getID());
            }
            System.out.println("");
        }

        System.out.println("");

        ReadJSON readJSON = new ReadJSON();
        //leggo i valori di default
        readJSON.readDefaultValue();
        Giocatore giocatore = readJSON.getGiocatore();
        Inventario inventario = readJSON.getInventario();

        ImageIcon icon = new ImageIcon(MinerMania.class.getResource("./grafica/texture/textureGiocatore/giocatore1/giocatoreStart.png"));
        JOptionPane.showMessageDialog(
                null,
                "Hello world",
                "Hello", JOptionPane.INFORMATION_MESSAGE,
                icon);

        //Propongo se caricare un salvataggio o di iniziare da capo
        int startGame = JOptionPane.showConfirmDialog(null,
                "Vuoi caricare un salvataggio?", //messaggio
                "MinerMania", //titolo
                JOptionPane.YES_NO_OPTION, // YES = 0; NO = 1
                JOptionPane.QUESTION_MESSAGE,
                icon
        );
        if (startGame == 0) {
            if (!readJSON.readFile()) {
                JOptionPane.showMessageDialog(null, "Salvataggio non presente o corrotto", "Errore", JOptionPane.ERROR_MESSAGE);
            } else {
                matrice = readJSON.getMatrice();
                giocatore = readJSON.getGiocatore();
                inventario = readJSON.getInventario();
            }
        }

        MainGUI gui = new MainGUI(matrice, giocatore, inventario);
        gui.updateGUI(matrice, giocatore);

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrice.setXY((int) (matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        giocatore.setXY(matrice.COLUMNS / 2, -1);
    }

}
