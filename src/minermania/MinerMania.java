package minermania;

import java.io.IOException;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Inventario;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        Inventario inventario = new Inventario(1,2,3);
        matrice.createMatrix();
        
        OggettoPosizionabile [][]matriceGenerata = matrice.getMatriceOggettiPosizionabili();
        System.out.println("Matrice GENERATA:");
        for(int i = 0; i<matrice.ROWS; i++){
            for(int j=0; j<matrice.COLUMNS; j++){
                System.out.print(matriceGenerata[i][j].getID());
            }
            System.out.println("");
        }
        
        System.out.println("");
        
        WriteJSON writeJson = new WriteJSON();
        writeJson.writeFile(matrice, inventario);
         
        ReadJSON readJson = new ReadJSON();
        readJson.readFile();
        //writeJson.writeFile(readJson.getMatrice());
        
        matrice = readJson.getMatrice();
        OggettoPosizionabile matriceLetta[][]=matrice.getMatriceOggettiPosizionabili();
        System.out.println("Matrice LETTA:");
        for(int i = 0; i<matrice.ROWS; i++){
            for(int j=0; j<matrice.COLUMNS; j++){
                System.out.print(matriceLetta[i][j].getID());
            }
            System.out.println("");
        }
        
        inventario = readJson.getInventario();
        System.out.println("Inventario: Pietre = " + inventario.getPietre() + "; Moenete = " + inventario.getMonete() + "; Diamanti = " + inventario.getDiamanti());
    }

}
