package minermania;

import java.io.IOException;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Inventario;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import minermania.grafica.MainGUI;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        Inventario inventario = new Inventario(1,2,3);
        matrice.createMatrix();
        
        OggettoPosizionabile [][]matriceGenerata = matrice.getMatriceOggettiPosizionabili();
        System.out.println("Matrice GENERATA:");
        for(int i = 0; i<Matrice.ROWS; i++){
            for(int j=0; j<Matrice.COLUMNS; j++){
                System.out.print(matriceGenerata[i][j].getID());
            }
            System.out.println("");
        }
        
        System.out.println("");
        
        MainGUI gui = new MainGUI();
        
        gui.updateGUI(matrice);
        
        WriteJSON writeJSON = new WriteJSON();
        writeJSON.writeFile(matrice, inventario);
            
    }

}
