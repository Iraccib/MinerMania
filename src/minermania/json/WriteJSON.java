package minermania.json;

import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.*;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class WriteJSON {
    
    String fileName = "./src/minermania/salvataggi/salvataggio.json";
    String charset = "UTF-8";
    
    //Bisogna gestire l'eccezione
    public void saveJSON(OggettoPosizionabile matrice[][], int ROWS, int COLUMNS) throws IOException{
        
        JSONObject jsonObject = new JSONObject();
        
        JSONArray rowsArray = new JSONArray();
        
        for(int i=0; i<ROWS; i++){
            JSONArray columnsArray = new JSONArray();
            for(int j=0; j<COLUMNS; j++){
                
                JSONObject materiale = new JSONObject();
                
                materiale.put("id", matrice[i][j].getID());
                materiale.put("dur", matrice[i][j].getDurezza());
                
                columnsArray.add(materiale);
            }
            rowsArray.add(columnsArray);
        }
        
        jsonObject.put("matrice", rowsArray);
        
        try {
         FileWriter file = new FileWriter(fileName);
         file.write(jsonObject.toJSONString());
         file.close();
      } catch (IOException e) {
            // TODO Auto-generated catch block
            
      }
    }
        
}
