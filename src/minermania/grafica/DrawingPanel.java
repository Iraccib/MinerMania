package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import minermania.gestioneMatrice.Matrice;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class DrawingPanel extends JPanel {
    
    public static final int WIDTH = 1024;
    public static final int HEIGHT = 768;
    
    Matrice matrice;
    
    public void setMatrice(Matrice matrice){
        this.matrice = matrice;
    }
    
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        
        renderMatrice(g);
        
    }//end paint
    
    //Metodo per renderizzare Matrice, è necessario prima invocare il metodo setMatrice
    private void renderMatrice(Graphics g){
        
        //Scorro ogni elemento della matrice per prelevare le texture
        
        //Indice i 
        for (int i=matrice.getY(); i<matrice.getY()+HEIGHT/OggettoPosizionabile.TEXTUREHEIGHTWIDHT; i++){
            for (int j=matrice.getX(); j<matrice.getX()+WIDTH/OggettoPosizionabile.TEXTUREHEIGHTWIDHT; j++){
                
                BufferedImage img = matrice.getOggettoPosizionabile(i, j).getTexture();
                
                g.drawImage(img, j*OggettoPosizionabile.TEXTUREHEIGHTWIDHT, i*OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
            }
            
        }
        
    }//end renderMatrice
    
}
