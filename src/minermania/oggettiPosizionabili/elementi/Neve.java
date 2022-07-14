package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Neve extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 50;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 0;
    
    public static final int ID = 6;
    //-----------------------------------

    //Metodi:
    public Neve() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Neve(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
