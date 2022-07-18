package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import minermania.gestioneMatrice.Matrice;
import minermania.oggettiPosizionabili.elementi.*;
import minermania.oggettiPosizionabili.OggettoPosizionabile;

public class DrawingPanel extends JPanel {

    public static final int WIDTH = 1024;
    public static final int HEIGHT = 768;

    private static BufferedImage textureVuoto =  new BufferedImage(OggettoPosizionabile.TEXTUREHEIGHTWIDHT, OggettoPosizionabile.TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
    private static BufferedImage textureTerra;
    private static BufferedImage texturePietra;
    private static BufferedImage textureOro;
    private static BufferedImage textureDiamante;
    private static BufferedImage textureBomba;
    private static BufferedImage textureNeve;

    Matrice matrice;
    
    public DrawingPanel(){
        try { //Gestione delle texture
            textureTerra = ImageIO.read(new File(Terra.TEXTUREPATH));
            texturePietra = ImageIO.read(new File(Pietra.TEXTUREPATH));
            textureOro = ImageIO.read(new File(Oro.TEXTUREPATH));
            textureDiamante = ImageIO.read(new File(Diamante.TEXTUREPATH));
            textureBomba = ImageIO.read(new File(Bomba.TEXTUREPATH));
            textureNeve = ImageIO.read(new File(Neve.TEXTUREPATH));
        } catch (IOException e) {
        }
    }

    public void setMatrice(Matrice matrice) {
        this.matrice = matrice;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        renderMatrice(g);

    }//end paint

    //Metodo per renderizzare Matrice, è necessario prima invocare il metodo setMatrice
    private void renderMatrice(Graphics g) {

        //Scorro ogni elemento della matrice per prelevare le texture
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();

        //Indice i (righe/asseY), scorre solo le righe che entrano nel DrawingPanel
        for (int i = matriceY; i < matriceY + HEIGHT / OggettoPosizionabile.TEXTUREHEIGHTWIDHT; i++) {

            //Indice j (colonne/asseX), scorre solo le colonne che entrano nel DrawingPanel
            for (int j = matriceX; j < matriceX + WIDTH / OggettoPosizionabile.TEXTUREHEIGHTWIDHT; j++) {

                int id = matrice.getOggettoPosizionabile(i, j).getID();

                switch (id) {
                    case Terra.ID:
                        g.drawImage(textureTerra, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    case Pietra.ID:
                        g.drawImage(texturePietra, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    case Oro.ID:
                        g.drawImage(textureOro, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    case Diamante.ID:
                        g.drawImage(textureDiamante, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    case Bomba.ID:
                        g.drawImage(textureBomba, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    case Neve.ID:
                        g.drawImage(textureNeve, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                        break;
                    default:
                        g.drawImage(textureVuoto, (j - matriceX) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, (i - matriceY) * OggettoPosizionabile.TEXTUREHEIGHTWIDHT, null);
                }

            }

        }

    }//end renderMatrice

}
