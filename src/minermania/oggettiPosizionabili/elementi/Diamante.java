package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Diamante extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 250;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 4;
    //-----------------------------------

    //Metodi:
    public Diamante() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Diamante(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
