package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Oro extends OggettiPosizionabili{
    
    public Oro(int x, int y){
        super(x, y);
        super.durezza = 200;
        
        //Espressa in percentuale
        super.probabilita = 10;
        super.id = 3;
    }
    

}//Fine Classe
