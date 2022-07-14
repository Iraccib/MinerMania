package minermania.json;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

import minermania.gestioneMatrice.Matrice;
import minermania.oggettiPosizionabili.OggettiPosizionabili;
import minermania.oggettiPosizionabili.elementi.*;

public class WriteJSON {
    
    String fileName = "../salvataggio/salvataggio.json";
    String charset = "UTF-8";
    
    //Bisogna gestire l'eccezione
    public void saveJSON(OggettiPosizionabili matrice[][], int ROWS, int COLUMNS) throws IOException{
        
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
                printWriter.print(matrice[i][j]);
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
    
        
}
