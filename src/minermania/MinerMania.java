package minermania;

import java.io.IOException;
import minermania.gestioneMatrice.Matrice;
import minermania.json.WriteJSON;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class MinerMania {

    public static void main(String[] args) throws IOException {
        
        
        //Test salvataggio matrice con metodo saveJSON
        Matrice matrice = new Matrice();
        matrice.createMatrix();
        
        OggettoPosizionabile matriceElementi[][] = new OggettoPosizionabile[100][100];
        
        for(int i=0; i<100; i++){
            for (int j=0; j<100; j++){
                matriceElementi[i][j]=matrice.getElemento(i,j);
            }
        }
        
        WriteJSON json = new WriteJSON();
        json.saveJSON(matriceElementi, 50, 100);
        
        
    }
    
}
