package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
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
        
    }
    
    private void renderMatrice(Graphics g){
        
        for (int i=0; i<Matrice.ROWS; i++){
            for (int j=0; j<Matrice.COLUMNS; j++){
                
                g.drawImage(matrice.getOggettoPosizionabile(i, j).getTexture(), j*32, i*32, null);
            }
            
        }
        
    }
    
}
