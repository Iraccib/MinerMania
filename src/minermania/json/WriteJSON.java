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
    
    /*
    public void saveJSON(OggettoPosizionabile matrice[][], int ROWS, int COLUMNS) throws IOException{
        
        PrintWriter printWriter = new PrintWriter(
            new BufferedWriter(
                new OutputStreamWriter(
                    new FileOutputStream(fileName), charset)), true);
        
        //Inizio JSON
        printWriter.print("{");
        
        //Salvataggio matrice
        printWriter.print('"' + "matrice" + '"' + ":[\n");
        for(int i=0; i<ROWS; i++){
            printWriter.print("[");
            for(int j=0; j<COLUMNS; j++){
                printWriter.print(matrice[i][j].getID());
                if((j+1) < COLUMNS){
                    printWriter.print(",");
                }
            }
            printWriter.print("]");
            if((i+1) < ROWS){
                printWriter.print(",");
            }
            printWriter.print("\n");
        }
        printWriter.print("]\n");
        //Fine salvataggio matrice
        
        //Fine JSON
        printWriter.print("}");
        //Chiusura file
        printWriter.close();
    }
    */
        
}
