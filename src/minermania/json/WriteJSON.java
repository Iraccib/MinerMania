package minermania.json;

import java.io.IOException;
import java.nio.file.*;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Inventario;
import org.json.simple.*;

public class WriteJSON {

    private final static String FILENAME = "./src/minermania/salvataggi/salvataggio.json";

    private JSONObject jsonObject;

    //Metodo per creare un file contenente stato del gioco (per ora solo la matrice)
    //Bisogna gestire l'eccezione
    public void writeFile(Matrice matrice, Inventario inventario) throws IOException {

        //Creo il JSON
        jsonObject = createJSON(matrice, inventario);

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
    private JSONObject createJSON(Matrice matrice, Inventario inventario) {
        //Creo l'oggetto JSON
        jsonObject = new JSONObject();

        //Aggiungo l'attributo array matrice
        jsonObject.put("matrice", createJSONMatrice(matrice));
        //Aggiungo l'attributo array inventario
        jsonObject.put("inventario", createJSONInventario(inventario));

        return jsonObject;
    }

    //Restituisce sotto formato JSONArray la matrice
    private JSONArray createJSONMatrice(Matrice matrice) {

        //Creo un array basato sulle righe della matrice
        JSONArray rowsArray = new JSONArray();

        for (int i = 0; i < Matrice.ROWS; i++) {
            //Creo un secondo array basato sulle colonne della matrice
            JSONArray columnsArray = new JSONArray();
            for (int j = 0; j < Matrice.COLUMNS; j++) {

                //Creo un oggetto materale per distinguere gli attributi id e dur (durezza)
                JSONObject materiale = new JSONObject();

                //Inserisco nell'oggetto i due attributi
                materiale.put("id", matrice.getOggettoPosizionabile(i, j).getID());
                //materiale.put("dur", matrice.getOggettoPosizionabile(i, j).getDurezza());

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
    private JSONArray createJSONInventario(Inventario inventario) {

        JSONArray inventarioArray = new JSONArray();
        //Oggetto per identificare i materiali
        JSONObject materiale = new JSONObject();
        /*DA SISTEMARE, troppo manuale*/
        materiale.put("pietre", inventario.getPietre());
        materiale.put("monete", inventario.getMonete());
        materiale.put("diamanti", inventario.getDiamanti());

        //Aggiungo l'oggetto all'array dell'inventario
        inventarioArray.add(materiale);

        return inventarioArray;
    }

    //Converto l'oggetto JSON in String
    private String JSONtoString(JSONObject jsonObject) {
        return jsonObject.toJSONString();
    }

}
