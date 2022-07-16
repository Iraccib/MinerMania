package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class Terra extends OggettoPosizionabile {

    //Parametri materiale:
    //-----------------------------------
    public static final int DUREZZA = 100;
    
    //Espressa in percentuale
    public static final int PROBABILITA = 60;
    
    public static final int ID = 1;
    
    public static final String TEXTUREPATH = "./src/minermania/grafica/texture/terra.png";
    //-----------------------------------

    //Metodi:
    public Terra(int row, int column) {
        super(row, column, DUREZZA, PROBABILITA, ID, TEXTUREPATH);
    }
    
    
    
}//end class
