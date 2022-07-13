package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Pietra extends OggettiPosizionabili{
    
    public Pietra(int x, int y){
        super(x, y);
        super.setDurezza(180);
        
        //Espressa in percentuale
        super.setProbabilita(20);
        super.setID(2);
    }


}//Fine Classe
