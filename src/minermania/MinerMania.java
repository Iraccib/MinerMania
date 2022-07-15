package minermania;

import java.io.IOException;
import minermania.gestioneMatrice.Matrice;
import minermania.json.ReadJSON;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class MinerMania {

    public static void main(String[] args) throws IOException {

        
        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        matrice.createMatrix();
        
        WriteJSON json = new WriteJSON();
        json.writeFile(matrice.getMatrix(), 50, 100);
         
        /* Test code ReadJSON.java
        ReadJSON stringRipristino = new ReadJSON();
        System.out.println(stringRipristino.readFileJSON());
        */
    }

}
