package minermania.oggettiPosizionabili.elementi;

import minermania.oggettiPosizionabili.OggettiPosizionabili;

/**
 *
 * @author Dario Biccari
 */
public class Esplosivo extends OggettiPosizionabili{
    
    public Esplosivo(int x, int y){
        super(x, y);
        super.durezza = 0;
        super.probabilita = 5;
        super.id = 6;
    }
  

}//Fine Classe
