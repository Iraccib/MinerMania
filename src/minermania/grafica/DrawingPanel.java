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
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();
        
        //Indice i (righe/asseY), scorre solo le righe che entrano nel DrawingPanel
        for (int i=matriceY; i<matriceY+HEIGHT/OggettoPosizionabile.TEXTUREHEIGHTWIDHT; i++){
            
            //Indice j (colonne/asseX), scorre solo le colonne che entrano nel DrawingPanel
            for (int j=matriceX; j<matriceX+WIDTH/OggettoPosizionabile.TEXTUREHEIGHTWIDHT; j++){
                
                BufferedImage img = matrice.getOggettoPosizionabile(i, j).getTexture();
                
                g.drawImage(img, (j-matriceX)*OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i-matriceY)*OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
            }
            
        }
        
    }//end renderMatrice
    
}
