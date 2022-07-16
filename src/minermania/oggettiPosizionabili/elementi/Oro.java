package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Oro extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 200;
    
    //Espressa in percentuale
    public static int PROBABILITA = 10;
    
    public static final int ID = 3;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/oro.png";
    //-----------------------------------

    //Metodi:
    public Oro(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }

}//end class
