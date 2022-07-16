package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import minermania.gestioneMatrice.Matrice;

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
    
    private void renderMatrice(Graphics g){
        
        for (int i=matrice.getY(); i<matrice.getY()+24; i++){
            for (int j=matrice.getX(); j<matrice.getX()+32; j++){
                
                BufferedImage img = matrice.getOggettoPosizionabile(i, j).getTexture();
                
                g.drawImage(img, j*img.getWidth(this), i*img.getHeight(this), this);
            }
            
        }
        
    }//end renderMatrice
    
}
