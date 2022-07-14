package minermania.json;

import java.io.FileNotFoundException;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.simple.*;

import minermania.gestioneMatrice.Matrice;

public class ReadJSON {
    String fileName = "./src/minermania/salvataggi/salvataggio.json";
    
    //Metodo che restituisce il contenuto di un file
    public String readFile(){

        String content = "{}";
        try {
            Path filePath = Path.of(fileName);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            
        } catch (IOException ex) {
            //To do
        }
        return content;
    }
    
    /* TO DO
    //Restituisce una matrice di OggettiPosizionabili contenuta in una string json
    public Matrice getMatriceFromJSONString(String json){

    }
    
    public Matrice readJSONFile(){
        return getMatriceFromJSONString(readFile());
    }*/
    
}
