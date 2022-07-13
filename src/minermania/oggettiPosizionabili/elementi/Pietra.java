package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

/**
 *
 * @author Dario Biccari
 */
public class Pietra extends OggettiPosizionabili{
    
    public Pietra(int x, int y){
        super(x, y);
        super.durezza = 180;
        
        //Espressa in percentuale
        super.probabilita = 20;
        super.id = 2;
    }


}//Fine Classe
