package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Terra extends OggettiPosizionabili{
    
    public Terra(int x, int y){
        super(x, y);
        super.setDurezza(100);
        
        //Espressa in percentuale
        super.setProbabilita(70);
        super.setID(1);
    }
   

}//Fine Classe
