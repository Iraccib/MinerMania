package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Vuoto extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static int DUREZZA = 0;
    
    //Espressa in percentuale
    public static int PROBABILITA = 5;
    
    public static int ID = 0;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/vuoto.png";
    //-----------------------------------

    //Metodi:
    public Vuoto(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }

}//end class
