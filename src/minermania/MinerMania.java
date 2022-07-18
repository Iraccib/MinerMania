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
import minermania.giocatore.Giocatore;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        Inventario inventario = new Inventario(1, 2, 3);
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
        
        int carburante = 10; //Il valore lo prendiamo dal JSON
        int potenza = 2000; //Il valore lo prendiamo dal JSON
        Giocatore giocatore = new Giocatore(carburante, potenza);

        MainGUI gui = new MainGUI(matrice, giocatore);
        gui.updateGUI(matrice);
        
        /*
        Timer timer = new Timer(10, new ActionListener() {
            int i = 0;
            @Override
            public void actionPerformed(ActionEvent e) {
                matrice.setXY(i, 0);
                gui.updateGUI(matrice);
                i++;
            }
        });
        timer.start();*/
        //timer.stop()

    }

}
