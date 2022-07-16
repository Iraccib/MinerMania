package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import minermania.gestioneMatrice.Matrice;

public class DrawingPanel extends JPanel {
    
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
        
        for (int i=0; i<Matrice.ROWS; i++){
            for (int j=0; j<Matrice.COLUMNS; j++){
                
                BufferedImage img = matrice.getOggettoPosizionabile(i, j).getTexture();
                
                g.drawImage(img, j*img.getWidth(this), i*img.getHeight(this), this);
            }
            
        }
        
    }//end renderMatrice
    
}
