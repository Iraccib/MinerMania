package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Diamante extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    private static int DUREZZA = 250;
    
    //Espressa in percentuale
    private static int PROBABILITA = 5;
    
    private static int ID = 4;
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
