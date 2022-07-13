package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Vuoto extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    private static int DUREZZA = 0;
    
    //Espressa in percentuale
    private static int PROBABILITA = 5;
    
    private static int ID = 0;
    //-----------------------------------

    //Metodi:
    public Vuoto() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Vuoto(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
