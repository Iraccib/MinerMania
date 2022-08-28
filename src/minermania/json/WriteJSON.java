package minermania.json;

import java.io.IOException;
import java.nio.file.*;
import static minermania.events.PopUp.CHOICESTEXTURE;
import minermania.Matrix;
import minermania.events.PopUp;
import minermania.player.*;
import org.json.simple.*;

public class WriteJSON {

    //Attributi:
    //Pathname in cui si trova il salvataggio
    private final static String PATHNAME = "./src/minermania/savegame/savegame.json";

    private JSONObject jsonObject;

    //Metodi:
    //Restituisce sotto formato JSONObject la matrice matrix
    private JSONObject createMatrixJSON(Matrix matrix) {
        JSONObject matrixObject = new JSONObject();
        matrixObject.put("rows", matrix.getRows());
        matrixObject.put("columns", matrix.getColumns());
        matrixObject.put("difficultyLevel", matrix.getDifficultyLevel());
        
        //Creo un array basato sulle righe della matrice
        JSONArray rowsArray = new JSONArray();

        for (int i = 0; i < matrix.getRows(); i++) {
            //Creo un secondo array basato sulle colonne della matrice
            JSONArray columnsArray = new JSONArray();
            for (int j = 0; j < matrix.getColumns(); j++) {

                //Creo un oggetto materale per distinguere gli attributi id e dur (durezza)
                JSONObject placeableJSONObject = new JSONObject();

                //Inserisco nell'oggetto i due attributi
                placeableJSONObject.put("id", matrix.getPlaceable(i, j).getID());

                //Durezza
                placeableJSONObject.put("h", matrix.getPlaceable(i, j).getHardness());

                //Aggiungo l'oggetto "materiale" nell'array colonna j
                columnsArray.add(placeableJSONObject);
            }
            //Ho scorso tutte le colonne della matrice
            //Allora aggiungo tutto l'array delle colonne sulla riga di indice i
            rowsArray.add(columnsArray);
        }

        matrixObject.put("elements", rowsArray);
        
        return matrixObject;
    }

    //Restituisce sotto formato JSONObject l'inventario inventory
    private JSONObject createInventoryJSON(Inventory inventory) {

        //Oggetto per identificare i materiali
        JSONObject inventoryJSONObject = new JSONObject();
        /*DA SISTEMARE, troppo manuale*/
        inventoryJSONObject.put("stones", inventory.getStones());
        inventoryJSONObject.put("coins", inventory.getCoins());
        inventoryJSONObject.put("diamonds", inventory.getDiamonds());

        return inventoryJSONObject;
    }

    //Restituisce sotto formato JSONObject il giocatore player
    private JSONObject createPlayerJSON(Player player) {

        //Oggetto per identificare le statistiche
        JSONObject playerJSONObject = new JSONObject();

        playerJSONObject.put("fuel", player.getFuel());
        playerJSONObject.put("power", player.getPower());
        playerJSONObject.put("fuelMax", player.getFuelMax());

        //Mi salvo le texture sbloccate dal giocatore
        JSONArray unlockedTextures = new JSONArray();
        playerJSONObject.put("unlockedTextures", unlockedTextures);
        for (int i = 0; i < CHOICESTEXTURE.length; i++) {
            unlockedTextures.add(player.isTextureUnlocked(i));
        }
        
        return playerJSONObject;
    }

    //Restituisce il JSON contenente gli attributi matrice/inventario
    private JSONObject createJSON(Matrix matrix, Inventory inventory, Player player) {
        //Creo l'oggetto JSON
        jsonObject = new JSONObject();

        //Aggiungo l'attributo array matrix
        jsonObject.put("matrix", createMatrixJSON(matrix));
        //Aggiungo l'attributo array inventory
        jsonObject.put("inventory", createInventoryJSON(inventory));
        //Aggiungo l'attributo array player
        jsonObject.put("player", createPlayerJSON(player));

        return jsonObject;
    }

    //Converto l'oggetto JSON in String
    private String JSONtoString(JSONObject jsonObject) {
        return jsonObject.toJSONString();
    }

    //Metodo per creare un file contenente lo stato del gioco
    //Restituisce true se la scrittura avviene con successo, sennò restituisce false
    public boolean writeFile(Matrix matrix, Inventory inventory, Player player) {
        //Creo il JSON
        jsonObject = createJSON(matrix, inventory, player);

        //Converto il JSON in String
        String jsonString = JSONtoString(jsonObject);

        //Scrivo il file
        try {
            Path path = Paths.get(PATHNAME);
            Files.writeString(path, jsonString);
        } catch (IOException e) {
            new PopUp().showPopUpException("Si è verificato un errore nella scrittura del salvataggio.\nSi prega di contattare gli sviluppatori");
        }

        return true;
    }//end metohd writeFile()

}//end class
