package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

public class Esplosivo extends OggettiPosizionabili {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 0;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 5;
    //-----------------------------------

    //Metodi:
    public Esplosivo() {
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

    public Esplosivo(int x, int y) {
        super.setXY(x, y);
        super.setDurezza(DUREZZA);
        super.setProbabilita(PROBABILITA);
        super.setID(ID);
    }

}//end class
