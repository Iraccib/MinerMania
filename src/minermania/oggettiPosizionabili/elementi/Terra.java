package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

/**
 *
 * @author Dario Biccari
 */
public class Terra extends OggettiPosizionabili{
    
    public Terra(int x, int y){
        super(x, y);
        super.durezza = 100;
        
        //Espressa in percentuale
        super.probabilita = 70;
        super.id = 1;
    }
   

}//Fine Classe
