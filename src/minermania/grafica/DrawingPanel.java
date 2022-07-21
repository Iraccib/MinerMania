package minermania.grafica;

import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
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

    private static final String TEXTUREFOLDERPATH = "./src/minermania/grafica/texture/texturePack";

    private static BufferedImage textureVuoto = new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
    private static BufferedImage textureTerra;
    private static BufferedImage texturePietra;
    private static BufferedImage textureOro;
    private static BufferedImage textureDiamante;
    private static BufferedImage textureBomba;
    private static BufferedImage textureNeve;
    private static BufferedImage textureGiocatore;

    private static BufferedImage backgroundImage;
    private static final String BACKGOUNDFOLDERPATH = "./src/minermania/grafica/texture/sfondo";
    private static final String GASSTATION = "./src/minermania/grafica/texture/sfondo/gasStation.png";
    private static BufferedImage textureGasStation;
    private static final String SHOP = "./src/minermania/grafica/texture/sfondo/shop.png";
    private static BufferedImage textureShop;

    private Matrice matrice;
    private Giocatore giocatore;

    private String giocatore_texturePath = Giocatore.TEXTUREPATH + DEFAULTTEXTURE + Giocatore.STATUSGIOCATORE[0];

    public DrawingPanel() {
        setTexturePack(6);
    }

    public void setMatrice(Matrice matrice) {
        this.matrice = matrice;

    }

    public void setGiocatore(Giocatore giocatore) {
        this.giocatore = giocatore;
    }

    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) g;

        renderStructure(g2d);
        //renderBackgound(g2d);
        renderMatrice(g2d);
        renderGiocatore(g2d);

    }//end paint

    //Metodo per renderizzare Matrice, è necessario prima invocare il metodo setMatrice
    private void renderMatrice(Graphics2D g) {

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

                Image texture = textureVuoto;

                switch (id) {
                    case Terra.ID:
                        texture = textureTerra;
                        break;
                    case Pietra.ID:
                        texture = texturePietra;
                        break;
                    case Oro.ID:
                        texture = textureOro;
                        break;
                    case Diamante.ID:
                        texture = textureDiamante;
                        break;
                    case Bomba.ID:
                        texture = textureBomba;
                        break;
                    case Neve.ID:
                        texture = textureNeve;
                        break;
                }
                g.drawImage(texture, x, y, null);
            }

        }

    }//end renderMatrice

    private void renderGiocatore(Graphics2D g) {
        int matriceX = matrice.getX();
        int matriceY = matrice.getY();
        int x = (giocatore.getX() - matriceX) * TEXTUREHEIGHTWIDHT;
        int y = (giocatore.getY() - matriceY) * TEXTUREHEIGHTWIDHT;
        g.drawImage(updateImage(), x, y, null);
    }//End method renderGiocatore()

    //Metodo per aggiornare l'immagine del giocatore
    private Image updateImage() {
        try {
            giocatore_texturePath = Giocatore.TEXTUREPATH + giocatore.getTextureSelected() + Giocatore.STATUSGIOCATORE[Giocatore.getDirectionGiocatore()];
            textureGiocatore = resizeImage(ImageIO.read(new File(giocatore_texturePath)));
        } catch (IOException ex) {
            Logger.getLogger(DrawingPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return textureGiocatore;
    }//End method updateImage()

    //To do
    private void renderEsplosione(Graphics2D g) {
    }

    public void setTexturePack(int texturePackID) {

        String bomba_texturePath = TEXTUREFOLDERPATH + texturePackID + "/bomba.png";
        String diamante_texturePath = TEXTUREFOLDERPATH + texturePackID + "/diamante.png";
        String neve_texturePath = TEXTUREFOLDERPATH + texturePackID + "/neve.png";
        String oro_texturePath = TEXTUREFOLDERPATH + texturePackID + "/oro.png";
        String pietra_texturePath = TEXTUREFOLDERPATH + texturePackID + "/pietra.png";
        String terra_texturePath = TEXTUREFOLDERPATH + texturePackID + "/terra.png";

        try { //Gestione delle texture
            textureTerra = resizeImage(ImageIO.read(new File(terra_texturePath)));
            texturePietra = resizeImage(ImageIO.read(new File(pietra_texturePath)));
            textureOro = resizeImage(ImageIO.read(new File(oro_texturePath)));
            textureDiamante = resizeImage(ImageIO.read(new File(diamante_texturePath)));
            textureBomba = resizeImage(ImageIO.read(new File(bomba_texturePath)));
            textureNeve = resizeImage(ImageIO.read(new File(neve_texturePath)));
        } catch (IOException e) {
        }
    }

    private BufferedImage resizeImage(BufferedImage originalImage) throws IOException {

        BufferedImage resizedImage = new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics2D.drawImage(originalImage, 0, 0, TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, null);
        graphics2D.dispose();
        return resizedImage;
    }

    private BufferedImage resizeBackground(BufferedImage originalImage) throws IOException {
        BufferedImage resizedImage = new BufferedImage(WIDTH, HEIGHT / 2, BufferedImage.TRANSLUCENT);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics2D.drawImage(originalImage, 0, 0, WIDTH, HEIGHT / 2, null);
        graphics2D.dispose();
        return resizedImage;
    }

    private void renderBackgound(Graphics2D g2d) {
        try {
            //Controllo se la matrice non ricopre tutta la schermata
            if (matrice.getY() < 0) {
                int pixelY = -matrice.getY() * TEXTUREHEIGHTWIDHT; //Calcolo la posizione della matrice in pixel
                backgroundImage = resizeBackground(ImageIO.read(new File(BACKGOUNDFOLDERPATH + "/sfondo6.png")));
                //Disegno il background (anche parziale)
                g2d.drawImage(backgroundImage, 0, -((HEIGHT / 2) - pixelY), null);
            }

        } catch (IOException ex) {
            Logger.getLogger(DrawingPanel.class.getName()).log(Level.SEVERE, null, ex);

        }
    }
    
    private BufferedImage resizeStructure(BufferedImage originalImage, int width, int height) throws IOException {

        BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TRANSLUCENT);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics2D.drawImage(originalImage, 0, 0, width, height, null);
        graphics2D.dispose();
        return resizedImage;
    }
    
    private void renderStructure(Graphics2D g2d) {
        try {
            //Controllo se la matrice non ricopre tutta la schermata
            if (matrice.getY() < 0) {
                int pixelY = -matrice.getY() * TEXTUREHEIGHTWIDHT; //Calcolo la posizione della matrice in pixel
                int originalXStation = ((matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (5); //5 è il numero del blocco (+1) in cui deve stare
                textureGasStation = resizeStructure(ImageIO.read(new File(GASSTATION)), TEXTUREHEIGHTWIDHT*2 , TEXTUREHEIGHTWIDHT*3);
                g2d.drawImage(textureGasStation, (originalXStation-matrice.getX())*TEXTUREHEIGHTWIDHT, pixelY-TEXTUREHEIGHTWIDHT*3, null);
            }

        } catch (IOException ex) {
            Logger.getLogger(DrawingPanel.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

}
