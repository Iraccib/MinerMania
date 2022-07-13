package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Oro extends OggettiPosizionabili{
    
    public Oro(int x, int y){
        super(x, y);
        super.setDurezza(200);
        
        //Espressa in percentuale
        super.setProbabilita(10);
        super.setID(3);
    }
    

}//Fine Classe
