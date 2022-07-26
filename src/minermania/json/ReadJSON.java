package minermania.json;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import static minermania.eventi.PopUp.CHOICESTEXTURE;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;

import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.giocatore.Inventario;
import org.json.simple.parser.ParseException;

public class ReadJSON {

    public final static String FILENAME = "./src/minermania/salvataggi/salvataggio.json";
    public final static String FILENAME_DEFAULTVALUE = "./src/minermania/salvataggi/default_value.json";

    private Matrice matrice = new Matrice();
    private Inventario inventario;
    private Giocatore giocatore;

    private JSONParser parser = new JSONParser();
    private JSONObject jsonObject;

    //Metodo che legge il contenuto di un salvataggio
    public boolean readFile() {

        String content;
        try {
            Path filePath = Path.of(FILENAME);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            return false;
        }

        //Leggo lo stato della matrice salvata
        readJSONMatrice();

        //Leggo lo stato dell'inventario salvato
        readJSONInventario();

        //Leggo lo stato del giocatore salvato
        readJSONGiocatore();
        

        return true; //Ritorna true se non riscontra errori

    }//End method readFile()

    //Leggo i valori di default del giocatore ed inventario
    public void readDefaultValue() {
        String content;
        try {
            Path filePath = Path.of(FILENAME_DEFAULTVALUE);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            //To do
        }

        //Leggo lo stato dell'inventario salvato
        readJSONInventario();

        //Leggo lo stato del giocatore salvato
        readJSONGiocatore();
    }

    //Restituisce un oggetto Matrice
    public Matrice getMatrice() {
        return matrice;
    }

    //Restituisce un oggetto Inventario
    public Inventario getInventario() {
        return inventario;
    }

    public Giocatore getGiocatore() {
        return giocatore;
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
    }//End method readJSONMatrice()

    //Leggo  lo stato dell'inventario salvato nel file e ci costruisco un nuovo inventario
    private void readJSONInventario() {
        JSONArray inventarioArray = new JSONArray();
        inventarioArray = (JSONArray) jsonObject.get("inventario");
        /*DA SISTEMARE, troppo manuale*/
        JSONObject elemento = (JSONObject) inventarioArray.get(0);
        int pietre = ((Long) elemento.get("pietre")).intValue();
        int monete = ((Long) elemento.get("monete")).intValue();
        int diamanti = ((Long) elemento.get("diamanti")).intValue();

        inventario = new Inventario(pietre, monete, diamanti);

    }//End method readJSONInventario()

    private void readJSONGiocatore() {
        JSONArray giocatoreArray = new JSONArray();
        giocatoreArray = (JSONArray) jsonObject.get("giocatore");

        JSONObject statistiche = (JSONObject) giocatoreArray.get(0);
        int carburante = ((Long) statistiche.get("carburante")).intValue();
        int potenza = ((Long) statistiche.get("potenza")).intValue();
        int carburanteMax = ((Long) statistiche.get("carburanteMax")).intValue();

        //Leggo le texture sbloccate dal giocatore
        JSONArray texture = (JSONArray) statistiche.get("texture");
        int[] textureSbloccate = new int[CHOICESTEXTURE.length];
        for (int i = 0; i < textureSbloccate.length; i++) {
            textureSbloccate[i] = ((Long) texture.get(i)).intValue();
        }

        giocatore = new Giocatore(carburante, potenza, carburanteMax, textureSbloccate);
    }//End method readJSONGiocatore()

}
