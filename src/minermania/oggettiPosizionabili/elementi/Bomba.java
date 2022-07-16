package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Bomba extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 0;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 5;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/bomba.png";
    //-----------------------------------

    //Metodi:
    public Bomba(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }

}//end class
