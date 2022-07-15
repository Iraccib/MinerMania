package minermania.json;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import org.json.simple.*;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class WriteJSON {

    private final static String FILENAME = "./src/minermania/salvataggi/salvataggio.json";

    private JSONObject jsonObject;

    //Bisogna gestire l'eccezione
    public void writeFile(OggettoPosizionabile matrice[][], int ROWS, int COLUMNS) throws IOException {

        //Creo il JSON
        jsonObject = createJSON(matrice, ROWS, COLUMNS);
        
        //Converto il JSON in String
        String jsonString = JSONtoString(jsonObject);
        
        //Scrivo il file
        try {
            Path path = Paths.get(FILENAME);
            Files.writeString(path, jsonString);
        } catch (IOException e) {
            //To do
        }
        
    }
    
    //Restituisce il JSON contenente gli attributi matrice/inventario
    private JSONObject createJSON(OggettoPosizionabile matrice[][], int ROWS, int COLUMNS) {
        //Creo l'oggetto JSON
        jsonObject = new JSONObject();
        
        //Aggiungo l'attributo array matrice
        jsonObject.put("matrice", createJSONMatrice(matrice, ROWS, COLUMNS)); 
        //Aggiungo l'attributo array inventario
        jsonObject.put("inventario", createJSONInventario(/*DA MODIFICARE*/));
        
        return jsonObject;
    }
    
    //Restituisce sotto formato JSONArray la matrice
    private JSONArray createJSONMatrice(OggettoPosizionabile matrice[][], int ROWS, int COLUMNS) {
        
        //Creo un array basato sulle righe della matrice
        JSONArray rowsArray = new JSONArray();

        for (int i = 0; i < ROWS; i++) {
            //Creo un secondo array basato sulle colonne della matrice
            JSONArray columnsArray = new JSONArray();
            for (int j = 0; j < COLUMNS; j++) {

                //Creo un oggetto materale per distinguere gli attributi id e dur (durezza)
                JSONObject materiale = new JSONObject();

                //Inserisco nell'oggetto i due attributi
                materiale.put("id", matrice[i][j].getID());
                materiale.put("dur", matrice[i][j].getDurezza());

                //Aggiungo l'oggetto "materiale" nell'array colonna j
                columnsArray.add(materiale);
            }
            //Ho scorso tutte le colonne della matrice
            //Allora aggiungo tutto l'array delle colonne sulla riga di indice i
            rowsArray.add(columnsArray);
        }
        
        return rowsArray;
    }
    
    //Restituisce sotto formato JSONArray l'inventario
    private JSONArray createJSONInventario(/*DA MODIFICARE*/){
        //TODO
        return null;
    }
    
    //Converto l'oggetto JSON in String
    private String JSONtoString(JSONObject jsonObject) {
        return jsonObject.toJSONString();
    }

}
