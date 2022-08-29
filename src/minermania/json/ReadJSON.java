package minermania.json;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import static minermania.events.PopUp.CHOICESTEXTURE;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;
import minermania.Matrix;
import minermania.events.PopUp;
import minermania.player.*;
import org.json.simple.parser.ParseException;

public class ReadJSON {

    //Attributi:
    public final static String FILENAME = "./src/minermania/savegame/savegame.json";
    public final static String FILENAME_DEFAULTVALUE = "./src/minermania/savegame/default_value.json";

    private Matrix matrix = new Matrix();
    private Inventory inventory;
    private Player player;

    private JSONParser parser = new JSONParser();
    private JSONObject jsonObject;

    //Metodi:
    //Leggo lo stato della matrice salvata nel file e ci costruisco una nuova matrice
    private void readMatrixJSON() {
       
        
        JSONObject matrixJSONObject = (JSONObject) jsonObject.get("matrix");
        
        int rows = ((Long) matrixJSONObject.get("rows")).intValue();
        int columns = ((Long) matrixJSONObject.get("columns")).intValue();
        int difficultyLevel = ((Long) matrixJSONObject.get("difficultyLevel")).intValue();
        matrix.setMatrixRowsColumns(rows, columns, difficultyLevel);
        
        JSONArray rowsArray = (JSONArray) matrixJSONObject.get("elements");

        for (int i = 0; i < matrix.getRows(); i++) {
            JSONArray columnsArray = (JSONArray) rowsArray.get(i);
            for (int j = 0; j < matrix.getColumns(); j++) {
                //Lego lo stato (id, h) di ogni elemento salvato e lo inserisco nella matrice Matrix
                JSONObject elements = (JSONObject) columnsArray.get(j);
                //Leggo lo stato id
                int id = ((Long) elements.get("id")).intValue();
                //Leggo lo stato h (che sta per hardness)
                int hardness = ((Long) elements.get("h")).intValue();

                matrix.createElement(id, i, j);
                matrix.getPlaceable(i, j).setHardness(hardness);
            }
        }
    }//end method readJSONMatrice()

    //Leggo lo stato dell'Inventario salvato nel file e ci costruisco un nuovo inventario
    private void readInventoryJSON() {
        
        JSONObject inventoryJSONObject = (JSONObject) jsonObject.get("inventory");
        int stones = ((Long) inventoryJSONObject.get("stones")).intValue();
        int coins = ((Long) inventoryJSONObject.get("coins")).intValue();
        int diamonds = ((Long) inventoryJSONObject.get("diamonds")).intValue();

        inventory = new Inventory(stones, coins, diamonds);
    }//end method readJSONInventario()

    //Leggo lo stato del Giocatore salvato nel file e ci costruisco un nuovo giocatore
    private void readPlayerJSON() {

        JSONObject playerJSONObject = (JSONObject) jsonObject.get("player");
        int fuel = ((Long) playerJSONObject.get("fuel")).intValue();
        int power = ((Long) playerJSONObject.get("power")).intValue();
        int fuelMax = ((Long) playerJSONObject.get("fuelMax")).intValue();

        //Leggo le texture sbloccate dal giocatore
        JSONArray unlockedTextures = (JSONArray) playerJSONObject.get("unlockedTextures");
        int[] unlockedTexturesArray = new int[CHOICESTEXTURE.length];
        for (int i = 0; i < unlockedTexturesArray.length; i++) {
            unlockedTexturesArray[i] = ((Long) unlockedTextures.get(i)).intValue();
        }

        player = new Player(fuel, power, fuelMax, unlockedTexturesArray);
    }//end method readJSONGiocatore()

    //Metodo che legge il contenuto di un salvataggio
    public boolean readFile() {
        //Prelevo il contenuto del file specificato da FILENAME sottoforma di stringa e lo salvo in content
        String content;
        try {
            Path filePath = Path.of(FILENAME);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            new PopUp().showPopUpException("Si è verificato un errore nella lettura del salvataggio.\nSi prega di contattare gli sviluppatori");
            return false;
        }

        //Leggo lo stato della matrice salvata
        readMatrixJSON();

        //Leggo lo stato dell'inventario salvato
        readInventoryJSON();

        //Leggo lo stato del giocatore salvato
        readPlayerJSON();

        return true; //Ritorna true se non riscontra errori
    }//end method readFile()

    //Leggo i valori di default del giocatore ed inventario
    public void readDefaultValue() {
        //Prelevo il contenuto del file specificato da FILENAME_DEFAULTVALUE sottoforma di stringa e lo salvo in content
        String content;
        try {
            Path filePath = Path.of(FILENAME_DEFAULTVALUE);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            new PopUp().showPopUpException("Si è verificato un errore nella lettura dei parametri di default.\nSi prega di contattare gli sviluppatori");
        }

        //Leggo lo stato dell'inventario salvato
        readInventoryJSON();

        //Leggo lo stato del giocatore salvato
        readPlayerJSON();
    }//end method readDefaultValue()

    //Restituisce un oggetto Matrix
    public Matrix getMatrix() {
        return matrix;
    }

    //Restituisce un oggetto Inventory
    public Inventory getInventory() {
        return inventory;
    }

    //Restituisce un oggetto Player
    public Player getPlayer() {
        return player;
    }

}//end class
