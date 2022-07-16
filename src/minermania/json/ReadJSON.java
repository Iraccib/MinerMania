package minermania.json;

import java.io.FileNotFoundException;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;

import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Inventario;
import minermania.oggettiPosizionabili.OggettoPosizionabile;
import org.json.simple.parser.ParseException;

public class ReadJSON {

    private final static String FILENAME = "./src/minermania/salvataggi/salvataggio.json";

    private Matrice matrice = new Matrice();
    private Inventario inventario;

    private JSONParser parser = new JSONParser();
    private JSONObject jsonObject;

    //Metodo che legge il contenuto di un salvataggio
    public void readFile() {

        String content;
        try {
            Path filePath = Path.of(FILENAME);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            //To do
        }
        
        //Leggo lo stato della matrice salvata
        readJSONMatrice();
        
        //Leggo lo stato dell'inventario salvato
        readJSONInventario();

    }

    //Restituisce un oggetto Matrice
    public Matrice getMatrice() {
        return matrice;
    }

    //Restituisce un oggetto Inventario
    public Inventario getInventario() {
        return inventario;
    }

    //Leggo lo stato della matrice salvata nel file e ci costruisco una nuova matrice
    private void readJSONMatrice() {        
        JSONArray rowsArray = new JSONArray();
        rowsArray = (JSONArray) jsonObject.get("matrice");

        for (int i = 0; i < Matrice.ROWS; i++) {
            JSONArray columnsArray = (JSONArray) rowsArray.get(i);
            for (int j = 0; j < Matrice.COLUMNS; j++) {

                JSONObject elemento = (JSONObject) columnsArray.get(j);
                int id = ((Long) elemento.get("id")).intValue();
                //int durezza = (int) elemento.get("id");

                matrice.createElemento(id, i, j);
                //matrice.getElemento(i, j).setDurezza(durezza);
            }
        }
    }
    
    //Leggo  lo stato dell'inventario salvato nel file e ci costruisco un nuovo inventario
    private void readJSONInventario() {
        JSONArray inventarioArray = new JSONArray();
        inventarioArray = (JSONArray) jsonObject.get("inventario");
        /*DA SISTEMARE, troppo manuale*/
        JSONObject elemento= (JSONObject) inventarioArray.get(0);
        int pietre = ((Long) elemento.get("pietre")).intValue();
        int monete = ((Long) elemento.get("monete")).intValue();
        int diamanti = ((Long) elemento.get("diamanti")).intValue();
        
        inventario = new Inventario(pietre, monete, diamanti);
        
    }

}
