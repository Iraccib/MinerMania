package minermania.grafica;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.oggettiPosizionabili.elementi.*;

public class DrawingPanel extends JPanel {

    public static final int WIDTH = 1056; //x32 1024 //x48 1008
    public static final int HEIGHT = 960;
    
    public static final int TEXTUREHEIGHTWIDHT = 48;
    public static final int ELEMENTSONSCREEN = WIDTH / TEXTUREHEIGHTWIDHT;
    public static final int DEFAULTTEXTURE = 1;
    
    private static int texturePack = 2;
    
    private static String bomba_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/bomba.png";
    private static String diamante_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/diamante.png";
    private static String neve_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/neve.png";
    private static String oro_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/oro.png";
    private static String pietra_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/pietra.png";
    private static String terra_texturePath = "./src/minermania/grafica/texture/texturePack" + texturePack + "/terra.png";
    

    private static Image textureVuoto =  new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
    private static Image textureTerra;
    private static Image texturePietra;
    private static Image textureOro;
    private static Image textureDiamante;
    private static Image textureBomba;
    private static Image textureNeve;
    private static Image textureGiocatore;

    private Matrice matrice;
    private Giocatore giocatore;
    private String giocatore_texturePath = Giocatore.TEXTUREPATH + DEFAULTTEXTURE + Giocatore.STATUSGIOCATORE[0];
    
    public DrawingPanel(){
        try { //Gestione delle texture
            textureTerra = ImageIO.read(new File(terra_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            texturePietra = ImageIO.read(new File(pietra_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            textureOro = ImageIO.read(new File(oro_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            textureDiamante = ImageIO.read(new File(diamante_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            textureBomba = ImageIO.read(new File(bomba_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            textureNeve = ImageIO.read(new File(neve_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
            textureGiocatore = ImageIO.read(new File(giocatore_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
        } catch (IOException e) {
        }
    }

    public void setMatrice(Matrice matrice) {
        this.matrice = matrice;
    }
    
    public void setGiocatore(Giocatore giocatore) {
        this.giocatore = giocatore;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        renderMatrice(g);
        renderGiocatore(g);

    }//end paint

    //Metodo per renderizzare Matrice, è necessario prima invocare il metodo setMatrice
    private void renderMatrice(Graphics g) {

        //Scorro ogni elemento della matrice per prelevare le texture
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();

        //Indice i (righe/asseY), scorre solo le righe che entrano nel DrawingPanel
        for (int i = matriceY; i < matriceY + HEIGHT / TEXTUREHEIGHTWIDHT; i++) {

            //Indice j (colonne/asseX), scorre solo le colonne che entrano nel DrawingPanel
            for (int j = matriceX; j < matriceX + WIDTH / TEXTUREHEIGHTWIDHT; j++) {

                int id = matrice.getOggettoPosizionabile(i, j).getID();
                
                int x = (j - matriceX) * TEXTUREHEIGHTWIDHT;
                int y = (i - matriceY) * TEXTUREHEIGHTWIDHT;

                switch (id) {
                    case Terra.ID:
                        g.drawImage(textureTerra, x, y, null);
                        break;
                    case Pietra.ID:
                        g.drawImage(texturePietra, x, y, null);
                        break;
                    case Oro.ID:
                        g.drawImage(textureOro, x, y, null);
                        break;
                    case Diamante.ID:
                        g.drawImage(textureDiamante, x, y, null);
                        break;
                    case Bomba.ID:
                        g.drawImage(textureBomba, x, y, null);
                        break;
                    case Neve.ID:
                        g.drawImage(textureNeve, x, y, null);
                        break;
                    default:
                        g.drawImage(textureVuoto, x, y, null);
                }

            }

        }

    }//end renderMatrice()
    
    private void renderGiocatore(Graphics g){
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();
        int x = (giocatore.getX() - matriceX) * TEXTUREHEIGHTWIDHT;
        int y = (giocatore.getY() - matriceY) * TEXTUREHEIGHTWIDHT;
        g.drawImage(updateImage(), x, y, null);
    }//End method renderGiocatore()
    
    //Metodo per aggiornare l'immagine del giocatore
    private Image updateImage(){
        try {
            giocatore_texturePath = Giocatore.TEXTUREPATH + giocatore.getTextureSelected() + Giocatore.STATUSGIOCATORE[Giocatore.getDirectionGiocatore()];
            textureGiocatore = ImageIO.read(new File(giocatore_texturePath)).getScaledInstance(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.SCALE_DEFAULT);
        } catch (IOException ex) {
            Logger.getLogger(DrawingPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return textureGiocatore;
    }//End method updateImage()
    
    //To do
    private void renderEsplosione(Graphics g){
    }

}
