package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Neve extends OggettiPosizionabili{
    
    public Neve(int x, int y){
        super(x, y);
        super.setDurezza(50);
        super.setProbabilita(0); //In percentuale
        super.setID(5);
    }
 

}//Fine Classe
