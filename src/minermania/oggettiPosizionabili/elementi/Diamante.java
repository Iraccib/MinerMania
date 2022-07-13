package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

/**
 *
 * @author Dario Biccari
 */
public class Diamante extends OggettiPosizionabili{
    
    public Diamante(int x, int y){
        super(x, y);
        super.durezza = 250;
        
        //Espressa in percentuale
        super.probabilita = 5;
        super.id = 4;
    }


}//Fine Classe
