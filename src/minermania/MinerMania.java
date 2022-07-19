package minermania;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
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

        int carburante = 10000; //Il valore lo prendiamo dal JSON
        int potenza = 10; //Il valore lo prendiamo dal JSON
        Giocatore giocatore = new Giocatore(carburante, potenza);
        int pietre = 0;//Il valore lo prendiamo dal JSON
        int monete = 0;//Il valore lo prendiamo dal JSON
        int diamanti = 0;//Il valore lo prendiamo dal JSON
        Inventario inventario = new Inventario(pietre, monete, diamanti);

        MainGUI gui = new MainGUI(matrice, giocatore, inventario);
        gui.updateGUI(matrice, giocatore);

        //Centratura iniziale della mappa (lascio tanti blocchi a destra quanti a sinistra)
        matrice.setXY((int) (matrice.COLUMNS - ELEMENTSONSCREEN) / 2, -(DrawingPanel.HEIGHT / TEXTUREHEIGHTWIDHT) / 2);
        //Centratura Giocatore (Voglio che sia un blocco sopra la matrice (-1)
        giocatore.setXY(matrice.COLUMNS / 2, -1);
    }

}
