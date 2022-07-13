package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Esplosivo extends OggettiPosizionabili{
    
    public Esplosivo(int x, int y){
        super(x, y);
        super.setDurezza(0);
        super.setProbabilita(5);
        super.setID(6);
    }
  

}//Fine Classe
