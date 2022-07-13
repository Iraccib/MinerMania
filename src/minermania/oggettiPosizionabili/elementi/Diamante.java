package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Diamante extends OggettiPosizionabili{
    
    public Diamante(int x, int y){
        super(x, y);
        super.setDurezza(250);
        
        //Espressa in percentuale
        super.setProbabilita(5);
        super.setID(4);
    }


}//Fine Classe
