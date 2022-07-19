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
import minermania.giocatore.*;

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
        
        int carburante = 10; //Il valore lo prendiamo dal JSON
        int potenza = 10; //Il valore lo prendiamo dal JSON
        Giocatore giocatore = new Giocatore(carburante, potenza);
        int pietre = 0;//Il valore lo prendiamo dal JSON
        int monete = 0;//Il valore lo prendiamo dal JSON
        int diamanti = 0;//Il valore lo prendiamo dal JSON
        Inventario inventario = new Inventario(pietre, monete, diamanti);
        
        MainGUI gui = new MainGUI(matrice, giocatore, inventario);
        gui.updateGUI(matrice, giocatore);
        
        //Test scrittura/lettura JSON di Giocatore
        WriteJSON writeJSON = new WriteJSON();
        writeJSON.writeFile(matrice, inventario, giocatore);
        
        ReadJSON readJSON = new ReadJSON();
        readJSON.readFile();
        Giocatore giocatore2 = readJSON.getGiocatore();
        System.out.println("\n GIOCATORE LETTO: CARBURANTE = " + giocatore2.getCarburante() + "; POTENZA = " + giocatore2.getPotenza());
        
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
