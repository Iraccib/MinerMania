package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Neve extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    private static int DUREZZA = 50;
    
    //Espressa in percentuale
    private static int PROBABILITA = 0;
    
    private static int ID = 5;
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
