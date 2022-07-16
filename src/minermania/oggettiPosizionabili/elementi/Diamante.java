package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Diamante extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 250;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 5;
    
    public static final int ID = 4;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/diamante.png";
    //-----------------------------------

    //Metodi:
    public Diamante(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }

}//end class
