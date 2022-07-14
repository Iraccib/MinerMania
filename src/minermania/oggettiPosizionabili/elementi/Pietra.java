package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Pietra extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    private static int DUREZZA = 120;
    
    //Espressa in percentuale
    private static int PROBABILITA = 15;
    
    public static final int ID = 2;
    //-----------------------------------

    //Metodi:
    public Pietra() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Pietra(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
