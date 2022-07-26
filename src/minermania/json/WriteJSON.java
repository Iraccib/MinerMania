package minermania.json;

import java.io.IOException;
import java.nio.file.*;
import static minermania.eventi.PopUp.CHOICESTEXTURE;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import org.json.simple.*;

public class WriteJSON {

    private final static String FILENAME = "./src/minermania/salvataggi/salvataggio.json";

    private JSONObject jsonObject;

    //Metodo per creare un file contenente stato del gioco (per ora solo la matrice)
    //Bisogna gestire l'eccezione
    public void writeFile(Matrice matrice, Inventario inventario, Giocatore giocatore) throws IOException {

        //Creo il JSON
        jsonObject = createJSON(matrice, inventario, giocatore);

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
    private JSONObject createJSON(Matrice matrice, Inventario inventario, Giocatore giocatore) {
        //Creo l'oggetto JSON
        jsonObject = new JSONObject();

        //Aggiungo l'attributo array matrice
        jsonObject.put("matrice", createJSONMatrice(matrice));
        //Aggiungo l'attributo array inventario
        jsonObject.put("inventario", createJSONInventario(inventario));
        //Aggiungo l'attributo array giocatore
        jsonObject.put("giocatore", createJSONGiocatore(giocatore));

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

    private JSONArray createJSONGiocatore(Giocatore giocatore) {

        JSONArray giocatoreArray = new JSONArray();
        //Oggetto per identificare le statistiche
        JSONObject statistiche = new JSONObject();

        statistiche.put("carburante", giocatore.getCarburante());
        statistiche.put("potenza", giocatore.getPotenza());
        statistiche.put("carburanteMax", giocatore.getCarburanteMax());

        //Mi salvo le texture sbloccate dal giocatore
        JSONArray texture = new JSONArray();
        statistiche.put("texture", texture);
        for (int i = 0; i < CHOICESTEXTURE.length; i++) {
            texture.add(giocatore.getTexture(i));
        }

        //Aggiungo l'oggetto all'array giocatore
        giocatoreArray.add(statistiche);

        return giocatoreArray;
    }

    //Converto l'oggetto JSON in String
    private String JSONtoString(JSONObject jsonObject) {
        return jsonObject.toJSONString();
    }

}
