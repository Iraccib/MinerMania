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
        
        WriteJSON writeJson = new WriteJSON();
        //writeJson.writeFile(matrice);
         
        ReadJSON readJson = new ReadJSON();
        readJson.readFile();
        writeJson.writeFile(readJson.getMatrice());
        
    }

}
