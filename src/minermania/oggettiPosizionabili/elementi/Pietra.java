package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Pietra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 120;
    
    //Espressa in percentuale
    public static int PROBABILITA = 15;
    
    public static final int ID = 2;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/pietra.png";
    //-----------------------------------

    //Metodi:
    public Pietra(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }

}//end class
