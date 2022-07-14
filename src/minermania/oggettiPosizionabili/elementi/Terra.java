package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Terra extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    private static final int DUREZZA = 100;
    
    //Espressa in percentuale
    private static final int PROBABILITA = 60;
    
    public static final int ID = 1;
    //-----------------------------------

    //Metodi:
    public Terra() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Terra(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
